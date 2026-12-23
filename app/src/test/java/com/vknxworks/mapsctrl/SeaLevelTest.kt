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

    /** The whole way through Mapsforge: a made-up island with steep sides, shaded for day and night. */
    @Test fun atNightTheSlopesTowardsTheLightAreLit() {
        val n = 1201
        val hgt = ByteArray(n * n * 2)
        for (y in 0 until n) for (x in 0 until n) {
            val r = Math.hypot(x - 600.0, y - 600.0)
            // 100 m high at the shore 300 cells from the middle, rising inland; the sea floor outside.
            val h = if (r < 300) (100 + (300 - r) * 3).toInt() else -200
            hgt[2 * (y * n + x)] = (h shr 8).toByte(); hgt[2 * (y * n + x) + 1] = h.toByte()
        }
        val file = object : org.mapsforge.map.layer.hills.DemFile {
            override fun getName() = "N62W007.hgt"
            override fun getSize() = hgt.size.toLong()
            override fun openInputStream(bufferSize: Int) = hgt.inputStream()
            override fun asStream() = hgt.inputStream()
            override fun asRawStream() = hgt.inputStream()
        }
        val folder = com.vknxworks.mapsctrl.map.SeaLevelDemFolder(object : org.mapsforge.map.layer.hills.DemFolder {
            override fun subs() = emptyList<org.mapsforge.map.layer.hills.DemFolder>()
            override fun files() = listOf<org.mapsforge.map.layer.hills.DemFile>(file)
        })
        class Info(f: org.mapsforge.map.layer.hills.DemFile) : org.mapsforge.map.layer.hills.HgtFileInfo(f, 62.0, -7.0, 63.0, -6.0, f.size)
        val lit = HashMap<Boolean, Pair<Int, Int>>()
        for (light in listOf(false, true)) {
            val algorithm = object : com.vknxworks.mapsctrl.map.SeaLevelHillShading(light) {
                fun shade(info: org.mapsforge.map.layer.hills.HgtFileInfo) = convert(null, 0, 0, 1, 12, 1e9, 1e9, info)
            }
            val out = algorithm.shade(Info(folder.files().first()))
            val side = Math.sqrt(out.size.toDouble()).toInt(); val axis = side - 2
            fun at(x: Int, y: Int) = out[(y * axis / 1200 + 1) * side + x * axis / 1200 + 1].toInt() and 0xFF
            lit[light] = at(450, 450) to at(750, 750)
        }
        // By day the slopes away from the light (south-east) are the darkest, at night the ones towards it the brightest.
        assertTrue(lit.toString(), lit[false]!!.second > lit[false]!!.first)
        assertTrue(lit.toString(), lit[true]!!.first > 2 * lit[true]!!.second)
        println("shade NW/SE day ${lit[false]} night ${lit[true]}")
    }

    /** What counts as the sea's colour, against the colours land is painted in before the shading. */
    @Test fun onlyTheSeaIsKept() {
        fun c(h: String) = h.removePrefix("#").toInt(16)
        fun in565(p: Int) = ((p shr 19 and 31) * 255 / 31 shl 16) or ((p shr 10 and 63) * 255 / 63 shl 8) or ((p shr 3 and 31) * 255 / 31)
        for (p in listOf(com.vknxworks.mapsctrl.map.CtrlRenderTheme.Day, com.vknxworks.mapsctrl.map.CtrlRenderTheme.Night)) {
            val water = c(p.water)
            assertTrue(org.mapsforge.map.android.graphics.SeaColour.matches(water, water))
            assertTrue(org.mapsforge.map.android.graphics.SeaColour.matches(in565(water), water))
            for (l in listOf(p.land, p.outside, p.green, p.forest, p.farm, p.residential, p.industrial, p.commercial, p.cemetery, p.sand, p.ice, p.military)) {
                assertFalse(l, org.mapsforge.map.android.graphics.SeaColour.matches(c(l), water)); assertFalse(l, org.mapsforge.map.android.graphics.SeaColour.matches(in565(c(l)), water))
            }
        }
    }
}
