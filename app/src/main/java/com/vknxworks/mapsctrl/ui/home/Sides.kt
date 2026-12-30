package com.vknxworks.mapsctrl.ui.home

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity

/**
 * The phone lies on its side: what is on top of the map and what is at the bottom don't fit under each other then,
 * so they stand beside each other, in the left and the right half.
 */
@Composable
internal fun onItsSide(): Boolean = LocalConfiguration.current.let { it.screenHeightDp < 480 && it.screenWidthDp > it.screenHeightDp }

/** Half of the width on its side, else all of it. */
internal fun Modifier.half(side: Boolean): Modifier = fillMaxWidth(if (side) 0.5f else 1f)

/** On its side a panel that is too high (large text) scrolls. */
@Composable
internal fun Modifier.sideScroll(side: Boolean): Modifier = if (side) verticalScroll(rememberScrollState()) else this

/** Text so large that three figures don't fit beside each other any more. */
@Composable
internal fun largeText(): Boolean = LocalDensity.current.fontScale >= 1.5f
