package com.vknxworks.mapsctrl.ui.home
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.layout.onSizeChanged

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.LocationSearching
import androidx.compose.material.icons.outlined.Terrain
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.pluralStringResource
import com.vknxworks.mapsctrl.ui.components.CtrlBottomSheet
import com.vknxworks.mapsctrl.ui.components.Group
import com.vknxworks.mapsctrl.ui.components.GroupRow
import com.vknxworks.mapsctrl.ui.components.GroupSwitch
import kotlinx.coroutines.launch
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.vknxworks.mapsctrl.R
import com.vknxworks.mapsctrl.container
import com.vknxworks.mapsctrl.map.Camera
import com.vknxworks.mapsctrl.map.MapController
import com.vknxworks.mapsctrl.routing.Units
import com.vknxworks.mapsctrl.search.Place
import com.vknxworks.mapsctrl.ui.common.rememberFmt
import com.vknxworks.mapsctrl.ui.components.CtrlButton
import com.vknxworks.mapsctrl.ui.components.CtrlCard
import com.vknxworks.mapsctrl.ui.components.CtrlSquareButton
import com.vknxworks.mapsctrl.ui.components.CtrlWordmark
import com.vknxworks.mapsctrl.ui.components.LocalBottomClearance
import com.vknxworks.mapsctrl.ui.components.ProfileButton
import com.vknxworks.mapsctrl.ui.components.SectionLabel
import com.vknxworks.mapsctrl.ui.theme.CtrlColors
import com.vknxworks.mapsctrl.ui.theme.CtrlShapes
import com.vknxworks.mapsctrl.ui.theme.CtrlType
import com.vknxworks.mapsctrl.ui.theme.Gutter
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow

/** Which of the round map buttons are shown: each level adds to the one before. */
internal object MapButtons {
    const val LOCATION = 0
    const val LAYERS = 1
    const val ZOOM = 2
    const val ALL = 3
}

/**
 * The most map buttons that fit whole in [heightDp] (44 dp each, 10 dp apart): "show my position" always, then
 * layers, then the two zoom buttons, then north up when the map is [turned].
 */
internal fun mapButtonsThatFit(heightDp: Float, turned: Boolean): Int {
    fun need(count: Int) = count * 44f + (count - 1) * 10f
    return when {
        heightDp >= need(if (turned) 5 else 4) -> MapButtons.ALL
        heightDp >= need(4) -> MapButtons.ZOOM
        heightDp >= need(2) -> MapButtons.LAYERS
        else -> MapButtons.LOCATION
    }
}

/** The Map tab over the map: wordmark and profile, search pill, map buttons, scale, credit and the place sheet. */
@Composable
fun MapOverlay(
    state: HomeState,
    controller: MapController,
    hasMaps: Boolean,
    hasPermission: Boolean,
    hasFix: Boolean,
    onAskLocation: () -> Unit,
    onRoute: (Place) -> Unit,
) {
    val c = LocalContext.current.container
    val settings by c.settings.settings.collectAsStateWithLifecycle()
    // The camera changes on every frame while the map moves; collected here so only this overlay follows it.
    val camera by controller.camera.collectAsStateWithLifecycle()
    // The heights of the top bar and of what sits at the bottom (place sheet, "no maps" card): the map buttons are
    // centred in the space between, so a tall sheet (large text, a long address) never covers them.
    val density = androidx.compose.ui.platform.LocalDensity.current
    var topHeight by remember { mutableStateOf(0.dp) }
    var bottomHeight by remember { mutableStateOf(0.dp) }
    val side = onItsSide()
    val panel = state.selected != null || !hasMaps
    Box(Modifier.fillMaxSize()) {
        // Top: a soft fade from the background so the wordmark reads over any map.
        Column(
            Modifier
                .onSizeChanged { topHeight = with(density) { it.height.toDp() } }
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(CtrlColors.Background.copy(alpha = 0.92f), CtrlColors.Background.copy(alpha = 0f))))
                .statusBarsPadding()
                // top = 16 dp like every other tab's title row, so the wordmark and the You button don't jump between tabs.
                .padding(start = Gutter, end = Gutter, top = 16.dp, bottom = 18.dp),
        ) {
            Row(Modifier.half(side).heightIn(min = 44.dp), verticalAlignment = Alignment.CenterVertically) {
                CtrlWordmark("Maps", Modifier.weight(1f))
                ProfileButton()
            }
            Spacer(Modifier.height(12.dp))
            SearchPill(onClick = { state.searchOpen = true }, modifier = Modifier.half(side))
        }

        // Right: compass, zoom, location.
        // When a tall place sheet leaves too little room for all of them, the buttons that have a gesture go first
        // (zoom: pinch or double tap; north up: turn the map), so the ones left are never squashed.
        // On its side: at the right edge, or in the left half under the search while a panel has the right half.
        androidx.compose.foundation.layout.BoxWithConstraints(
            when {
                !side -> Modifier.fillMaxSize().padding(top = topHeight, bottom = bottomHeight)
                panel -> Modifier.fillMaxHeight().half(true).padding(top = topHeight).navigationBarsPadding().padding(bottom = LocalBottomClearance.current)
                else -> Modifier.fillMaxSize().statusBarsPadding().padding(bottom = bottomHeight)
            },
        ) {
        val fits = mapButtonsThatFit(maxHeight.value, turned = camera.rotation != 0f)
        Column(
            Modifier.align(Alignment.CenterEnd).padding(end = Gutter),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.End,
        ) {
            var layersOpen by remember { mutableStateOf(false) }
            if (fits >= MapButtons.LAYERS) CtrlSquareButton(Icons.Outlined.Layers, stringResource(R.string.layers), onClick = { layersOpen = true })
            if (layersOpen) LayersSheet(onDismiss = { layersOpen = false })
            if (camera.rotation != 0f && fits >= MapButtons.ALL) {
                CtrlSquareButton(Icons.Filled.Navigation, stringResource(R.string.north_up), onClick = {
                    if (state.follow == Follow.COMPASS) state.follow = Follow.FOLLOW
                    controller.rotate(0f)
                }, modifier = Modifier.rotate(camera.rotation))
            }
            if (fits >= MapButtons.ZOOM) {
                CtrlSquareButton(Icons.Outlined.Add, stringResource(R.string.zoom_in), onClick = controller::zoomIn)
                CtrlSquareButton(Icons.Outlined.Remove, stringResource(R.string.zoom_out), onClick = controller::zoomOut)
            }
            val (icon, desc) = when (state.follow) {
                Follow.OFF -> Icons.Outlined.LocationSearching to R.string.location_show
                Follow.FOLLOW -> Icons.Filled.MyLocation to R.string.location_compass
                Follow.COMPASS -> Icons.Filled.Explore to R.string.location_stop
            }
            CtrlSquareButton(
                icon,
                stringResource(desc),
                tint = if (state.follow != Follow.OFF) CtrlColors.AccentText else CtrlColors.Text,
                onClick = {
                    if (!hasPermission) {
                        onAskLocation()
                    } else {
                        state.follow = when (state.follow) {
                            Follow.OFF -> Follow.FOLLOW
                            Follow.FOLLOW -> Follow.COMPASS
                            Follow.COMPASS -> { controller.rotate(0f); Follow.OFF }
                        }
                    }
                },
            )
        }
        }

        // Bottom: scale and credit, then the place sheet or the "no maps" card.
        Column(
            Modifier.align(if (side) Alignment.BottomEnd else Alignment.BottomCenter).half(side)
                .onSizeChanged { bottomHeight = with(density) { it.height.toDp() } }
                .then(if (side) Modifier.statusBarsPadding() else Modifier)
                .navigationBarsPadding().padding(bottom = LocalBottomClearance.current),
        ) {
            Row(Modifier.fillMaxWidth().padding(horizontal = Gutter, vertical = 6.dp), verticalAlignment = Alignment.Bottom) {
                // The scale keeps its own width; with large text it's the credit that gives way (on one line, shortened).
                ScaleBar(camera.metersPerPixel, settings.units)
                Spacer(Modifier.width(12.dp))
                Box(Modifier.weight(1f), contentAlignment = Alignment.BottomEnd) {
                    Text(
                        stringResource(R.string.osm_credit),
                        style = CtrlType.Data.copy(fontSize = MaterialTheme.typography.labelSmall.fontSize),
                        color = CtrlColors.Muted,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(CtrlColors.Background.copy(alpha = 0.75f))
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                    )
                }
            }
            val sel = state.selected
            when {
                sel != null -> PlaceSheet(sel, onClose = { state.selected = null }, onRoute = { onRoute(sel) }, modifier = if (side) Modifier.weight(1f, fill = false) else Modifier)
                !hasMaps -> NoMapsCard(side)
            }
            if (!hasFix && state.follow != Follow.OFF && hasPermission && sel == null) {
                Text(
                    stringResource(R.string.location_waiting),
                    style = MaterialTheme.typography.bodySmall,
                    color = CtrlColors.Muted,
                    modifier = Modifier.padding(horizontal = Gutter + 4.dp, vertical = 4.dp),
                )
            }
        }
    }
}

@Composable
fun SearchPill(onClick: () -> Unit, modifier: Modifier = Modifier) {
    val text = stringResource(R.string.search_hint)
    Row(
        modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(CtrlShapes.Card)
            .background(CtrlColors.Surface.copy(alpha = 0.96f))
            .border(1.dp, CtrlColors.ControlOutline, CtrlShapes.Card)
            .clickable(role = Role.Button, onClick = onClick)
            .semantics { contentDescription = text }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Outlined.Search, null, Modifier.size(20.dp), tint = CtrlColors.Muted)
        Spacer(Modifier.width(12.dp))
        Text(text, style = MaterialTheme.typography.bodyLarge, color = CtrlColors.Muted, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

/** A map scale: the longest round distance that fits in about 100dp. */
@Composable
fun ScaleBar(metersPerPixel: Double, units: Units, modifier: Modifier = Modifier) {
    if (metersPerPixel <= 0.0) return
    val density = LocalDensity.current.density
    val fmt = rememberFmt()
    val maxMeters = metersPerPixel * 100 * density
    val (meters, label) = when (units) {
        Units.METRIC -> {
            val nice = niceNumber(maxMeters)
            nice to fmt.distance(nice, units)
        }
        Units.IMPERIAL -> {
            val feet = maxMeters * 3.28084
            if (feet < 5280) {
                val nf = niceNumber(feet)
                nf / 3.28084 to stringResource(R.string.unit_ft, nf.toInt())
            } else {
                val nm = niceNumber(feet / 5280)
                nm * 1609.344 to stringResource(R.string.unit_mi, java.text.NumberFormat.getNumberInstance().format(nm))
            }
        }
    }
    val widthDp = (meters / metersPerPixel / density).toFloat().dp
    Column(modifier) {
        Text(label, style = CtrlType.Data, color = CtrlColors.Text, maxLines = 1, softWrap = false, modifier = Modifier.background(CtrlColors.Background.copy(alpha = 0.6f), RoundedCornerShape(4.dp)).padding(horizontal = 3.dp))
        Spacer(Modifier.height(2.dp))
        Box(Modifier.width(widthDp).height(4.dp).clip(RoundedCornerShape(2.dp)).background(CtrlColors.Text))
    }
}

private fun niceNumber(max: Double): Double {
    val exp = 10.0.pow(floor(log10(max)))
    val f = max / exp
    val n = when { f >= 5 -> 5.0; f >= 2 -> 2.0; else -> 1.0 }
    return n * exp
}

/** Map layers: hillshading, with a way to get the terrain data it needs. */
@Composable
private fun LayersSheet(onDismiss: () -> Unit) {
    val c = LocalContext.current.container
    val scope = rememberCoroutineScope()
    val fmt = rememberFmt()
    val settings by c.settings.settings.collectAsStateWithLifecycle()
    val tiles by c.terrain.files.collectAsStateWithLifecycle()
    CtrlBottomSheet(onDismissRequest = onDismiss) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).navigationBarsPadding()) {
            Text(stringResource(R.string.layers), style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = Gutter))
            Group(footer = stringResource(R.string.hillshading_footer)) {
                GroupSwitch(
                    stringResource(R.string.hillshading),
                    if (tiles.isEmpty()) stringResource(R.string.hillshading_no_data)
                    else stringResource(R.string.hillshading_subtitle, pluralStringResource(R.plurals.terrain_tiles, tiles.size, tiles.size), fmt.bytes(tiles.values.sum())),
                    settings.hillshading,
                    Icons.Outlined.Terrain,
                ) { v -> scope.launch { c.settings.update { it.copy(hillshading = v) } } }
                GroupRow(
                    stringResource(R.string.terrain_get),
                    stringResource(R.string.terrain_get_subtitle),
                    icon = Icons.Outlined.Download,
                    showChevron = true,
                    onClick = { onDismiss(); c.openTab.value = TAB_DOWNLOADS },
                )
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun NoMapsCard(side: Boolean) {
    val c = LocalContext.current.container
    CtrlCard(Modifier.fillMaxWidth().padding(horizontal = Gutter, vertical = 8.dp)) {
        SectionLabel(stringResource(R.string.no_maps_label))
        Spacer(Modifier.height(6.dp))
        Text(stringResource(R.string.no_maps_title), style = MaterialTheme.typography.titleLarge)
        // (On its side there is only room for the title and the button.)
        if (!side) {
            Spacer(Modifier.height(4.dp))
            Text(stringResource(R.string.no_maps_body), style = MaterialTheme.typography.bodyMedium, color = CtrlColors.Muted)
        }
        Spacer(Modifier.height(14.dp))
        CtrlButton(stringResource(R.string.no_maps_action), onClick = { c.openTab.value = TAB_DOWNLOADS }, icon = Icons.Outlined.Download, modifier = Modifier.fillMaxWidth())
    }
}
