package com.vknxworks.mapsctrl.map

import org.mapsforge.map.layer.hills.AThreadedHillShading.ComputingParams
import org.mapsforge.map.layer.hills.AdaptiveClasyHillShading
import org.mapsforge.map.layer.hills.DemFile
import org.mapsforge.map.layer.hills.DemFolder
import java.io.FilterInputStream
import java.io.InputStream

/**
 * The elevation tiles also hold the depth of the sea, and at the coast the height jumps from the land to the sea
 * floor in one cell. Hillshading drew that jump as a row of dark blocks in the water, following the tiles' coarse
 * coastline instead of the map's. Read through this folder, everything below sea level is level 0, and
 * [SeaLevelHillShading] leaves every cell that touches level 0 unshaded: the sea is flat, and the land keeps its
 * shading.
 *
 * A few areas of dry land lie below sea level (the Dead Sea, Death Valley, the Caspian shore…): their tiles keep
 * their depths ([SeaLevel.keepsDepths]; none of them has a sea coast), and a height of exactly 0 becomes 1 metre
 * there, so nothing in them counts as sea.
 */
class SeaLevelDemFolder(private val folder: DemFolder) : DemFolder {
    override fun subs(): Iterable<DemFolder> = folder.subs().map { SeaLevelDemFolder(it) }
    override fun files(): Iterable<DemFile> = folder.files().map { SeaLevelDemFile(it, land = SeaLevel.keepsDepths(it.name)) }
    override fun equals(other: Any?) = other is SeaLevelDemFolder && other.folder == folder
    override fun hashCode() = folder.hashCode()
}

private class SeaLevelDemFile(private val file: DemFile, private val land: Boolean) : DemFile {
    override fun getName(): String = file.name
    override fun getSize(): Long = file.size
    override fun openInputStream(bufferSize: Int): InputStream = SeaLevelStream(file.openInputStream(bufferSize), land)
    override fun asStream(): InputStream = SeaLevelStream(file.asStream(), land)
    override fun asRawStream(): InputStream = SeaLevelStream(file.asRawStream(), land)
}

/**
 * Mapsforge's hillshading, with every cell that has a corner at sea level (exactly 0 after [SeaLevelDemFolder])
 * left unshaded: the last step from the lowest land to the water, which follows the tiles' coarse coastline,
 * isn't drawn as a line in the sea.
 *
 * For the night map ([light]): Mapsforge only ever darkens, and dark shade on a nearly black map can't be seen. There
 * the slopes that face the light get a light tone instead.
 */
open class SeaLevelHillShading(private val light: Boolean = false) :
    AdaptiveClasyHillShading(ClasyParams().setAsymmetryFactor(if (light) 0.95 else AsymmetryFactorDefault), IsHqEnabledDefault) {
    // The other way round, the slopes towards the light are the ones that get the tone.
    override fun azimuthalDotProduct(a: Double, b: Double): Double = if (light) super.azimuthalDotProduct(-a, -b) else super.azimuthalDotProduct(a, b)

    override fun processUnitElement_2x2(nw: Double, sw: Double, se: Double, ne: Double, dsf: Double, outputIx: Int, computingParams: ComputingParams): Int =
        if (SeaLevel.touchesSea(nw, sw, se, ne)) super.processUnitElement_2x2(0.0, 0.0, 0.0, 0.0, dsf, outputIx, computingParams)
        else super.processUnitElement_2x2(nw, sw, se, ne, dsf, outputIx, computingParams)

    override fun processUnitElement_4x4(
        nw: Double, sw: Double, se: Double, ne: Double, nwnw: Double, wnw: Double, wsw: Double, swsw: Double, ssw: Double, sse: Double,
        sese: Double, ese: Double, ene: Double, nene: Double, nne: Double, nnw: Double, dsf: Double, outputIx: Int, computingParams: ComputingParams,
    ): Int =
        if (SeaLevel.touchesSea(nw, sw, se, ne)) {
            super.processUnitElement_4x4(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, dsf, outputIx, computingParams)
        } else {
            super.processUnitElement_4x4(nw, sw, se, ne, nwnw, wnw, wsw, swsw, ssw, sse, sese, ese, ene, nene, nne, nnw, dsf, outputIx, computingParams)
        }
}

object SeaLevel {
    private val NAME = Regex("""([NS])(\d{2})([EW])(\d{3})""")

    /** Boxes of whole degrees (south, west, north, east: the tiles' south-west corners) with dry land below sea level. */
    private val DEPRESSIONS = listOf(
        intArrayOf(29, 35, 33, 35),     // Dead Sea, Jordan valley, Sea of Galilee
        intArrayOf(35, -118, 36, -117), // Death Valley
        intArrayOf(32, -117, 33, -116), // Salton Sea
        intArrayOf(28, 25, 30, 28),     // Qattara Depression
        intArrayOf(11, 40, 14, 41),     // Danakil
        intArrayOf(42, 88, 42, 90),     // Turpan
        intArrayOf(36, 46, 47, 54),     // Caspian Sea and its shore
    )

    /** True for an elevation tile ("N31E035", with or without an extension) that must keep its heights below sea level. */
    fun keepsDepths(name: String): Boolean {
        val m = NAME.find(name.uppercase()) ?: return false
        val lat = m.groupValues[2].toInt() * if (m.groupValues[1] == "S") -1 else 1
        val lon = m.groupValues[4].toInt() * if (m.groupValues[3] == "W") -1 else 1
        return DEPRESSIONS.any { lat in it[0]..it[2] && lon in it[1]..it[3] }
    }

    /** True when one of a cell's four corners is at sea level. */
    fun touchesSea(nw: Double, sw: Double, se: Double, ne: Double) = nw == 0.0 || sw == 0.0 || se == 0.0 || ne == 0.0

    /**
     * Rewrites [len] bytes of .hgt data (16-bit, high byte first) at [off]: every height below zero becomes zero,
     * or with [land] (a tile of dry land below sea level) the depths stay and every zero becomes one.
     * [position] is how far into the file the first byte is, [pending] whether the byte before it was the high
     * byte of a height to rewrite; returns the same for the byte after the last. "No data" (-32768) is left alone.
     */
    fun flatten(buf: ByteArray, off: Int, len: Int, position: Long, pending: Boolean, land: Boolean = false): Boolean {
        var low = pending
        var even = position % 2 == 0L
        for (i in off until off + len) {
            if (even) {
                val high = buf[i].toInt() and 0xFF
                if (land) {
                    low = high == 0
                } else {
                    // 0x80 is "no data" (heights that far down don't exist); 0x81..0xFF is below sea level.
                    low = high > 0x80
                    if (low) buf[i] = 0
                }
            } else {
                if (low) {
                    if (!land) buf[i] = 0 else if (buf[i].toInt() == 0) buf[i] = 1
                }
                low = false
            }
            even = !even
        }
        return low
    }
}

private class SeaLevelStream(input: InputStream, private val land: Boolean) : FilterInputStream(input) {
    private var position = 0L
    private var pending = false
    private val one = ByteArray(1)

    // Mapsforge reads the heights one byte at a time.
    override fun read(): Int {
        val b = `in`.read()
        if (b < 0) return -1
        one[0] = b.toByte()
        pending = SeaLevel.flatten(one, 0, 1, position, pending, land)
        position++
        return one[0].toInt() and 0xFF
    }

    override fun read(b: ByteArray, off: Int, len: Int): Int {
        val n = `in`.read(b, off, len)
        if (n > 0) {
            pending = SeaLevel.flatten(b, off, n, position, pending, land)
            position += n
        }
        return n
    }

    override fun skip(n: Long): Long {
        val skipped = `in`.skip(n)
        if (skipped > 0) {
            position += skipped
            pending = false
        }
        return skipped
    }

    override fun markSupported() = false
}
