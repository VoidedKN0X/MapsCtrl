package com.vknxworks.mapsctrl

import com.vknxworks.mapsctrl.map.SeaLevel
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SeaLevelTest {
    private fun hgt(vararg heights: Int) = ByteArray(heights.size * 2) { i ->
        val v = heights[i / 2]
        (if (i % 2 == 0) v shr 8 else v).toByte()
    }

    @Test
    fun theSeaFloorBecomesSeaLevelAndTheLandStays() {
        val data = hgt(58, 1, -15, -1558, 0, 822, -32768, -1)
        assertFalse(SeaLevel.flatten(data, 0, data.size, 0, false))
        assertArrayEquals(hgt(58, 1, 0, 0, 0, 822, -32768, 0), data)
    }

    @Test
    fun aHeightSplitOverTwoReadsIsStillLifted() {
        val whole = hgt(300, -15, -300, 7)
        val expected = hgt(300, 0, 0, 7)
        // Every way of cutting the bytes in two reads gives the same result.
        for (cut in 0..whole.size) {
            val data = whole.copyOf()
            val pending = SeaLevel.flatten(data, 0, cut, 0, false)
            SeaLevel.flatten(data, cut, data.size - cut, cut.toLong(), pending)
            assertArrayEquals("cut at $cut", expected, data)
        }
    }

    @Test
    fun onlyTheAskedBytesAreTouched() {
        val data = hgt(-5, -5, -5)
        SeaLevel.flatten(data, 2, 2, 2, false)
        assertArrayEquals(hgt(-5, 0, -5), data)
    }

    @Test
    fun dryLandBelowSeaLevelKeepsItsHeights() {
        assertTrue(SeaLevel.keepsDepths("N31E035.hgt"))   // Dead Sea
        assertTrue(SeaLevel.keepsDepths("N36W117"))       // Death Valley
        assertTrue(SeaLevel.keepsDepths("n33w116.zip"))   // Salton Sea
        assertTrue(SeaLevel.keepsDepths("N45E050.hgt"))   // Caspian shore
        assertFalse(SeaLevel.keepsDepths("N62W007.hgt"))  // Faroe Islands
        assertFalse(SeaLevel.keepsDepths("N32W118.hgt"))  // the Pacific coast beside the Salton Sea's tiles
        assertFalse(SeaLevel.keepsDepths("N31E034.hgt"))  // the Mediterranean coast beside the Dead Sea's tile
        assertFalse(SeaLevel.keepsDepths("S31E035.hgt"))
        assertFalse(SeaLevel.keepsDepths("notes.txt"))
    }

    @Test
    fun aTileOfDryLandBelowSeaLevelKeepsItsDepthsAndHasNoSeaLevel() {
        val whole = hgt(-430, 0, 1, 256, -1, -32768, 0)
        val expected = hgt(-430, 1, 1, 256, -1, -32768, 1)
        for (cut in 0..whole.size) {
            val data = whole.copyOf()
            val pending = SeaLevel.flatten(data, 0, cut, 0, false, land = true)
            SeaLevel.flatten(data, cut, data.size - cut, cut.toLong(), pending, land = true)
            assertArrayEquals("cut at $cut", expected, data)
        }
    }

    @Test
    fun aCellWithACornerAtSeaLevelIsLeftUnshaded() {
        assertTrue(SeaLevel.touchesSea(4.0, 0.0, 12.0, 30.0))
        assertTrue(SeaLevel.touchesSea(0.0, 0.0, 0.0, 0.0))
        assertFalse(SeaLevel.touchesSea(4.0, 1.0, 12.0, 30.0))
        assertFalse(SeaLevel.touchesSea(-4.0, -1.0, 12.0, 30.0))
    }
}
