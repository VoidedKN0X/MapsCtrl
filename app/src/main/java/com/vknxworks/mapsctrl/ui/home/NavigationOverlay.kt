package com.vknxworks.mapsctrl.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.ForkLeft
import androidx.compose.material.icons.filled.ForkRight
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.RampLeft
import androidx.compose.material.icons.filled.RampRight
import androidx.compose.material.icons.filled.RoundaboutLeft
import androidx.compose.material.icons.filled.RoundaboutRight
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Straight
import androidx.compose.material.icons.filled.TurnLeft
import androidx.compose.material.icons.filled.TurnRight
import androidx.compose.material.icons.filled.TurnSharpLeft
import androidx.compose.material.icons.filled.TurnSharpRight
import androidx.compose.material.icons.filled.TurnSlightLeft
import androidx.compose.material.icons.filled.TurnSlightRight
import androidx.compose.material.icons.filled.UTurnLeft
import androidx.compose.material.icons.filled.UTurnRight
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vknxworks.mapsctrl.R
import com.vknxworks.mapsctrl.container
import com.vknxworks.mapsctrl.nav.NavState
import com.vknxworks.mapsctrl.routing.Instructions
import com.vknxworks.mapsctrl.routing.SpeedLimit
import com.vknxworks.mapsctrl.routing.TurnKind
import com.vknxworks.mapsctrl.settings.AppSettings
import com.vknxworks.mapsctrl.ui.common.height
import com.vknxworks.mapsctrl.ui.common.rememberFmt
import com.vknxworks.mapsctrl.ui.components.CtrlCard
import com.vknxworks.mapsctrl.ui.components.CtrlHeroCard
import com.vknxworks.mapsctrl.ui.components.CtrlSquareButton
import com.vknxworks.mapsctrl.ui.components.SectionLabel
import com.vknxworks.mapsctrl.ui.theme.CtrlColors
import com.vknxworks.mapsctrl.ui.theme.CtrlType
import com.vknxworks.mapsctrl.ui.theme.Gutter
import com.vknxworks.mapsctrl.ui.theme.JetBrainsMono

/** Turn-by-turn: next-turn card on top; time, distance, speed and the speed limit at the bottom. */
@Composable
fun NavigationOverlay(
    state: NavState,
    settings: AppSettings,
    panned: Boolean,
    onRecenter: () -> Unit,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    /** Where in this view your position is free of the panels. */
    onFree: (Offset) -> Unit,
) {
    val c = LocalContext.current.container
    val fmt = rememberFmt()
    val p = state.progress
    val side = onItsSide()
    val large = largeText()
    val warnings = state.overSpeed || (settings.speedCameras && p?.cameraAhead != null)
    // On its side and with larger text the zoom buttons stand beside the speed: at the edge they would cover a warning.
    val inRow = side || LocalDensity.current.fontScale > 1.1f
    Box(Modifier.fillMaxSize()) {
        // Keeps the status bar readable over a light map.
        Box(Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars).background(CtrlColors.Background.copy(alpha = 0.85f)))
        // Right side: zoom and recenter.
        val buttons: @Composable () -> Unit = {
            CtrlSquareButton(Icons.Outlined.Add, stringResource(R.string.zoom_in), onClick = onZoomIn)
            CtrlSquareButton(Icons.Outlined.Remove, stringResource(R.string.zoom_out), onClick = onZoomOut)
            if (panned && !inRow) CtrlSquareButton(Icons.Filled.MyLocation, stringResource(R.string.nav_recenter), onClick = onRecenter, tint = CtrlColors.AccentText)
        }
        if (!inRow) {
            Column(Modifier.align(Alignment.CenterEnd).padding(end = Gutter), verticalArrangement = Arrangement.spacedBy(10.dp)) { buttons() }
        }

        // The gap between the speed and the zoom buttons: the last free place when the panels leave none between them.
        var gap by remember { mutableStateOf(Rect.Zero) }
        TopAndBottom(side, gap, onFree) {
        Column(
            // (the half-clear background keeps the text readable over a light map)
            Modifier.statusBarsPadding().then(if (side) Modifier.navigationBarsPadding() else Modifier)
                .background(CtrlColors.Background.copy(alpha = 0.85f), RoundedCornerShape(bottomStart = if (side) 0.dp else 22.dp, bottomEnd = 22.dp))
                .padding(horizontal = Gutter, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            val hint = p?.nextHint
            val label = when {
                state.rerouting -> stringResource(R.string.nav_rerouting)
                state.waitingForLocation -> stringResource(R.string.nav_waiting)
                state.follow && p?.offRoute == true -> stringResource(R.string.follow_off_track)
                p?.offRoute == true -> stringResource(R.string.nav_off_route)
                state.follow -> stringResource(R.string.follow_label)
                else -> stringResource(R.string.nav_next)
            }
            // With large text and a warning up, "then" stands beside the distance: a line more for the street's name.
            val then = p?.followingHint?.takeIf { p.gapToFollowing < 300 && hint?.kind != TurnKind.ARRIVE }
            // "Next" says the least then, so that word makes room too; "Off the route" and the like stay.
            val tight = warnings && (side || large)
            val plain = !state.rerouting && !state.waitingForLocation && p?.offRoute != true
            val thenBeside = then != null && tight
            CtrlHeroCard(label = if (tight && plain) null else label, modifier = Modifier.weight(1f, fill = false)) {
                Row(Modifier.weight(1f, fill = false), verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        if (state.rerouting) Icons.Outlined.Sync else turnIcon(hint?.kind ?: TurnKind.STRAIGHT),
                        null,
                        Modifier.size(56.dp),
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                if (p != null) fmt.distance(p.distanceToNext, settings.units) else "–",
                                style = CtrlType.Readout,
                                modifier = Modifier.weight(1f),
                                maxLines = 1, overflow = TextOverflow.Ellipsis, autoSize = androidx.compose.foundation.text.TextAutoSize.StepBased(minFontSize = CtrlType.Readout.fontSize * 0.6f, maxFontSize = CtrlType.Readout.fontSize, stepSize = 1.sp),
                            )
                            if (then != null && thenBeside) {
                                Spacer(Modifier.width(8.dp))
                                Then(then)
                            }
                        }
                        Text(
                            if (state.follow) state.destination.name else if (hint != null) Instructions.title(fmt.words, hint) else state.destination.name,
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = if (inRow) 5 else 3,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false),
                        )
                    }
                }
                if (then != null && !thenBeside) Then(then)
            }
            if (state.overSpeed) {
                Row(
                    Modifier.fillMaxWidth().clip(MaterialTheme.shapes.large).background(CtrlColors.Error).padding(horizontal = 16.dp, vertical = if (tight) 6.dp else 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Filled.Speed, null, Modifier.size(20.dp), tint = CtrlColors.OnError)
                    Spacer(Modifier.width(10.dp))
                    Text(stringResource(R.string.nav_over_speed), style = MaterialTheme.typography.titleSmall, color = CtrlColors.OnError)
                }
            }
            p?.cameraAhead?.takeIf { settings.speedCameras }?.let { d ->
                Row(
                    Modifier.fillMaxWidth().clip(MaterialTheme.shapes.large).background(CtrlColors.Error).padding(horizontal = 16.dp, vertical = if (tight) 6.dp else 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Filled.CameraAlt, null, Modifier.size(20.dp), tint = CtrlColors.OnError)
                    Spacer(Modifier.width(10.dp))
                    Text(stringResource(R.string.nav_camera, fmt.distance(d, settings.units)), style = MaterialTheme.typography.titleSmall, color = CtrlColors.OnError)
                }
            }
        }

        // On its side: the right half.
        Column(
            Modifier.then(if (side) Modifier.statusBarsPadding() else Modifier)
                .navigationBarsPadding().padding(horizontal = Gutter, vertical = if (side) 8.dp else 12.dp),
        ) {
            Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                val limit = p?.speedLimit?.takeIf { settings.speedLimit }
                if (limit != null) SpeedLimitSign(limit)
                val speed = state.fix?.speed
                if (speed != null) {
                    val over = limit?.kmh != null && speed * 3.6f > limit.kmh + 3
                    Column(
                        Modifier.clip(MaterialTheme.shapes.large).background(CtrlColors.Surface).border(1.dp, CtrlColors.Outline, MaterialTheme.shapes.large).padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(fmt.speed(speed, settings.units), style = CtrlType.Readout.copy(fontSize = 30.sp), color = if (over) CtrlColors.Error else CtrlColors.Text)
                        Text(fmt.speedUnit(settings.units), style = CtrlType.Label, color = CtrlColors.Muted)
                    }
                }
                if (inRow) {
                    Spacer(Modifier.weight(1f).height(48.dp).onGloballyPositioned { gap = it.boundsInRoot() })
                    buttons()
                }
            }
            Spacer(Modifier.height(10.dp))
            CtrlCard(if (side) Modifier.fillMaxWidth().weight(1f, fill = false) else Modifier.fillMaxWidth()) {
                // On its side and with large text only the figures scroll: Mute and End always stay on the screen.
                Column(if (side) Modifier.weight(1f, fill = false).sideScroll(true) else if (large) Modifier.heightIn(max = if (warnings) 108.dp else 150.dp).sideScroll(true) else Modifier) {
                if (p?.arrived == true) {
                    SectionLabel(stringResource(R.string.nav_arrived_label))
                    Text(state.destination.name, style = MaterialTheme.typography.headlineSmall, maxLines = if (large) 4 else 2, overflow = TextOverflow.Ellipsis)
                }
                Readouts(large) { m ->
                    Readout(stringResource(R.string.nav_arrival), p?.let { fmt.arrival(it.timeLeftSeconds) } ?: "–", m)
                    Readout(stringResource(R.string.nav_time_left), p?.let { fmt.duration(it.timeLeftSeconds) } ?: "–", m)
                    Readout(stringResource(R.string.nav_distance_left), p?.let { fmt.distance(it.distanceLeft, settings.units) } ?: "–", m)
                }
                state.stops.firstOrNull()?.let { stop ->
                    Text(stringResource(R.string.nav_next_stop, stop.name), style = MaterialTheme.typography.bodySmall, color = CtrlColors.Muted, maxLines = if (large) 2 else 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(top = 8.dp))
                }
                if (state.follow) {
                    val st = state.stats
                    Spacer(Modifier.height(12.dp))
                    Readouts(large) { m ->
                        Readout(stringResource(R.string.follow_done), st?.let { fmt.distance(it.distance, settings.units) } ?: "–", m)
                        Readout(stringResource(R.string.follow_moving), st?.let { fmt.duration(it.movingMs / 1000.0) } ?: "–", m)
                        Readout(stringResource(R.string.follow_average), st?.takeIf { it.movingMs > 0 }?.let { fmt.speed(it.movingAverage.toFloat(), settings.units) + " " + fmt.speedUnit(settings.units) } ?: "–", m)
                    }
                    val elevation = state.elevation
                    if (elevation != null && p != null) {
                        val along = (state.route.cumulative.lastOrNull() ?: 0.0) - p.distanceLeft
                        Spacer(Modifier.height(10.dp))
                        Readouts(large) { m ->
                            Readout(stringResource(R.string.follow_climb_left), fmt.height(elevation.ascentAfter(along), settings.units), m)
                            Readout(stringResource(R.string.follow_progress), "${((along / (state.route.cumulative.lastOrNull() ?: 1.0).coerceAtLeast(1.0)) * 100).toInt().coerceIn(0, 100)} %", m)
                            Readout(stringResource(R.string.follow_top_speed), st?.let { fmt.speed(it.maxSpeed, settings.units) + " " + fmt.speedUnit(settings.units) } ?: "–", m)
                        }
                    }
                }
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    CtrlSquareButton(
                        if (state.muted || !settings.voice) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                        stringResource(if (state.muted) R.string.nav_unmute else R.string.nav_mute),
                        onClick = { c.navigation.toggleMute() },
                        size = 52.dp,
                    )
                    if (panned && inRow) CtrlSquareButton(Icons.Filled.MyLocation, stringResource(R.string.nav_recenter), onClick = onRecenter, tint = CtrlColors.AccentText, size = 52.dp)
                    com.vknxworks.mapsctrl.ui.components.CtrlButton(
                        stringResource(R.string.nav_end),
                        onClick = { c.navigation.stop() },
                        icon = if (panned && inRow) null else Icons.Outlined.Close,
                        narrow = panned && inRow,
                        container = CtrlColors.Raised,
                        content = CtrlColors.Text,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
        }
    }
}

/**
 * The panel at the bottom gets the height it wants, the one at the top what is left, so that they never touch: what is
 * short of room there is the street's name, never a warning. On its side they have a half of the width each.
 */
@Composable
private fun TopAndBottom(side: Boolean, gap: Rect, onFree: (Offset) -> Unit, content: @Composable () -> Unit) {
    val bar = WindowInsets.statusBars.getTop(LocalDensity.current)
    val density = LocalDensity.current.density
    val scope = rememberCoroutineScope()
    var last by remember { mutableStateOf<Offset?>(null) }
    androidx.compose.ui.layout.Layout(content, Modifier.fillMaxSize()) { (top, bottom), c ->
        val w = if (side) c.maxWidth / 2 else c.maxWidth
        val b = bottom.measure(androidx.compose.ui.unit.Constraints(w, w, 0, c.maxHeight))
        val t = top.measure(androidx.compose.ui.unit.Constraints(w, w, 0, if (side) c.maxHeight else (c.maxHeight - b.height - 8.dp.roundToPx()).coerceAtLeast(0)))
        val spot = freeSpot(c.maxWidth, c.maxHeight, side, if (side) bar else t.height, c.maxHeight - b.height, gap, density)
        layout(c.maxWidth, c.maxHeight) {
            t.place(0, 0)
            b.place(c.maxWidth - w, c.maxHeight - b.height)
            if (spot != last) { last = spot; scope.launch { onFree(spot) } }
        }
    }
}

/**
 * Where your position stands on the map while navigating: in the middle as long as that is free, else as close to it as
 * the panels let it, from [from] to [to] pixels down; on its side in the right half. Without room for the arrow there
 * it's the [gap] between the speed and the zoom buttons.
 */
internal fun freeSpot(width: Int, height: Int, side: Boolean, from: Int, to: Int, gap: Rect, density: Float): Offset {
    val room = 28 * density
    val x = if (side) width * 0.75f else width / 2f
    if (to - from >= 2 * room) return Offset(x, (height / 2f).coerceIn(from + room, to - room))
    return if (gap.width >= room) gap.center else Offset(x, (from + to) / 2f)
}

/** The turn right after the next one. */
@Composable
private fun Then(hint: com.vknxworks.mapsctrl.routing.TurnHint) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(stringResource(R.string.nav_then).uppercase(), style = CtrlType.LabelStrong)
        Spacer(Modifier.width(8.dp))
        Icon(turnIcon(hint.kind), null, Modifier.size(20.dp))
    }
}

/** Three figures beside each other; with large text under each other, so that none is cut. */
@Composable
private fun Readouts(large: Boolean, content: @Composable (Modifier) -> Unit) {
    if (large) Column { content(Modifier.fillMaxWidth()) }
    else Row(verticalAlignment = Alignment.CenterVertically) { content(Modifier.weight(1f)) }
}

@Composable
private fun Readout(label: String, value: String, modifier: Modifier) {
    if (largeText()) {
        androidx.compose.foundation.layout.FlowRow(modifier, horizontalArrangement = Arrangement.SpaceBetween, itemVerticalAlignment = Alignment.CenterVertically) {
            SectionLabel(label)
            Text(value, style = CtrlType.Data.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold), color = CtrlColors.Text)
        }
        return
    }
    Column(modifier) {
        SectionLabel(label)
        Spacer(Modifier.height(4.dp))
        Text(value, style = CtrlType.Data.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold), color = CtrlColors.Text, maxLines = 1, overflow = TextOverflow.Ellipsis, autoSize = androidx.compose.foundation.text.TextAutoSize.StepBased(minFontSize = 11.sp, maxFontSize = 18.sp, stepSize = 1.sp))
    }
}

/** A round speed-limit sign: red ring, the number in mono. */
@Composable
fun SpeedLimitSign(limit: SpeedLimit) {
    Box(
        Modifier.size(64.dp).clip(CircleShape).background(Color.White).border(6.dp, Color(0xFFD93636), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        val v = limit.signValue
        Text(
            v?.toString() ?: "∞",
            fontFamily = JetBrainsMono,
            fontWeight = FontWeight.Bold,
            fontSize = if ((v ?: 0) >= 100) 19.sp else 22.sp,
            color = Color(0xFF0B0B0D),
            textAlign = TextAlign.Center,
        )
    }
}

fun turnIcon(kind: TurnKind): ImageVector = when (kind) {
    TurnKind.STRAIGHT, TurnKind.BEELINE, TurnKind.OFF_ROUTE -> Icons.Filled.Straight
    TurnKind.LEFT -> Icons.Filled.TurnLeft
    TurnKind.SLIGHT_LEFT -> Icons.Filled.TurnSlightLeft
    TurnKind.SHARP_LEFT -> Icons.Filled.TurnSharpLeft
    TurnKind.RIGHT -> Icons.Filled.TurnRight
    TurnKind.SLIGHT_RIGHT -> Icons.Filled.TurnSlightRight
    TurnKind.SHARP_RIGHT -> Icons.Filled.TurnSharpRight
    TurnKind.KEEP_LEFT -> Icons.Filled.ForkLeft
    TurnKind.KEEP_RIGHT -> Icons.Filled.ForkRight
    TurnKind.U_TURN_LEFT, TurnKind.U_TURN -> Icons.Filled.UTurnLeft
    TurnKind.U_TURN_RIGHT -> Icons.Filled.UTurnRight
    TurnKind.ROUNDABOUT -> Icons.Filled.RoundaboutRight
    TurnKind.ROUNDABOUT_LEFT -> Icons.Filled.RoundaboutLeft
    TurnKind.EXIT_LEFT -> Icons.Filled.RampLeft
    TurnKind.EXIT_RIGHT -> Icons.Filled.RampRight
    TurnKind.ARRIVE -> Icons.Filled.Flag
}
