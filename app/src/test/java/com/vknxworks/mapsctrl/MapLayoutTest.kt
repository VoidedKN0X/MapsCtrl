package com.vknxworks.mapsctrl

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import com.vknxworks.mapsctrl.map.fitShares
import com.vknxworks.mapsctrl.map.middleFor
import com.vknxworks.mapsctrl.ui.home.MapButtons
import com.vknxworks.mapsctrl.ui.home.freeSpot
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

    @Test
    fun yourPositionStandsWhereThePanelsLeaveTheMapFree() {
        val none = Rect.Zero
        // The middle is free: it stays there.
        assertEquals(Offset(500f, 1000f), freeSpot(1000, 2000, false, 400, 1500, none, 2f))
        // Tall panels: as close to the middle as they let it.
        assertEquals(Offset(500f, 844f), freeSpot(1000, 2000, false, 400, 900, none, 2f))
        assertEquals(Offset(500f, 1156f), freeSpot(1000, 2000, false, 1100, 1500, none, 2f))
        // On its side: the right half.
        assertEquals(Offset(1500f, 344f), freeSpot(2000, 1000, true, 50, 400, none, 2f))
        // No room between the panels: between the speed and the zoom buttons, when that is wide enough.
        assertEquals(Offset(550f, 1020f), freeSpot(1000, 2000, false, 950, 1000, Rect(500f, 1000f, 600f, 1040f), 2f))
        assertEquals(Offset(500f, 975f), freeSpot(1000, 2000, false, 950, 1000, Rect(500f, 1000f, 520f, 1040f), 2f))
    }

    @Test
    fun theMiddleOfTheMapMovesWithTheHeading() {
        val p = com.vknxworks.mapsctrl.geo.LatLon(0.0, 0.0)
        val m = 111_320.0 / 100 // 100 pixels are one degree
        fun check(north: Double, east: Double, c: com.vknxworks.mapsctrl.geo.LatLon) {
            assertEquals(north, c.lat, 1e-6)
            assertEquals(east, c.lon, 1e-6)
        }
        // 100 pixels under the middle, north up: the middle lies north of you; heading east: east of you.
        check(1.0, 0.0, middleFor(p, 0f, 100f, 0f, m))
        check(0.0, 1.0, middleFor(p, 0f, 100f, 90f, m))
        // 100 pixels to the right: the middle lies west of you, heading east north of you.
        check(0.0, -1.0, middleFor(p, 100f, 0f, 0f, m))
        check(1.0, 0.0, middleFor(p, 100f, 0f, 90f, m))
    }
}
