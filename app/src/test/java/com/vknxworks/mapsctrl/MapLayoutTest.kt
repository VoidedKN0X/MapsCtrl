package com.vknxworks.mapsctrl

import com.vknxworks.mapsctrl.map.fitShares
import com.vknxworks.mapsctrl.ui.home.MapButtons
import com.vknxworks.mapsctrl.ui.home.mapButtonsThatFit
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MapLayoutTest {
    @Test
    fun buttonsDropInOrderWhenASheetLeavesLittleRoom() {
        assertEquals(MapButtons.ALL, mapButtonsThatFit(400f, turned = false))
        assertEquals(MapButtons.ALL, mapButtonsThatFit(206f, turned = false))
        // A turned map has a fifth button (north up): it goes first.
        assertEquals(MapButtons.ZOOM, mapButtonsThatFit(206f, turned = true))
        assertEquals(MapButtons.ALL, mapButtonsThatFit(260f, turned = true))
        assertEquals(MapButtons.LAYERS, mapButtonsThatFit(205f, turned = false))
        assertEquals(MapButtons.LAYERS, mapButtonsThatFit(98f, turned = false))
        assertEquals(MapButtons.LOCATION, mapButtonsThatFit(97f, turned = false))
        assertEquals(MapButtons.LOCATION, mapButtonsThatFit(0f, turned = true))
    }

    @Test
    fun routeFitsBetweenTheCards() {
        // A 2000 px map at density 2: a 500 px card on top and a 600 px card at the bottom.
        val (top, bottom) = fitShares(2000, 500, 600, 2f)
        assertEquals((500 + 104) / 2000.0, top, 1e-9)
        assertEquals((600 + 32) / 2000.0, bottom, 1e-9)
        // Cards that would leave nothing: a fifth of the height stays free, in the same proportion.
        val (t2, b2) = fitShares(1000, 600, 600, 2f)
        assertEquals(0.8, t2 + b2, 1e-9)
        assertTrue(t2 > b2)
        assertEquals(0.25 to 0.25, fitShares(0, 10, 10, 2f))
    }
}
