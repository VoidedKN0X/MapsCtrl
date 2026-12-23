// In Mapsforge's own package: its canvas for Android can only be extended from here.
package org.mapsforge.map.android.graphics

import org.mapsforge.core.graphics.Bitmap
import org.mapsforge.core.graphics.Canvas
import org.mapsforge.core.graphics.GraphicFactory
import org.mapsforge.core.model.Rectangle
import kotlin.math.abs

/**
 * Keeps hillshading off the sea. The elevation tiles are coarse in places (cells of half a kilometre) and hold heights
 * above zero well outside the map's coastline, which drew a stair of blocks in the water. The sea is already painted,
 * in the colour [water], when the shading comes: those pixels stay as they are. (Lakes and rivers are painted after it.)
 */
class SeaKeepingGraphics(private val base: GraphicFactory, private val water: Int) : GraphicFactory by base {
    override fun createCanvas(): Canvas = SeaKeepingCanvas(water)
}

private class SeaKeepingCanvas(private val water: Int) : AndroidCanvas() {
    private var tile: android.graphics.Bitmap? = null
    private var before = IntArray(0)
    private var after = IntArray(0)

    override fun setBitmap(bitmap: Bitmap?) {
        super.setBitmap(bitmap)
        tile = bitmap?.let { AndroidGraphicFactory.getBitmap(it) }
    }

    override fun destroy() {
        super.destroy()
        tile = null
    }

    override fun shadeBitmap(bitmap: Bitmap?, hillRect: Rectangle?, tileRect: Rectangle?, magnitude: Float, color: Int, external: Boolean) {
        val t = tile
        if (t == null || !t.isMutable) return super.shadeBitmap(bitmap, hillRect, tileRect, magnitude, color, external)
        val w = t.width
        val h = t.height
        if (before.size != w * h) {
            before = IntArray(w * h)
            after = IntArray(w * h)
        }
        t.getPixels(before, 0, w, 0, 0, w, h)
        super.shadeBitmap(bitmap, hillRect, tileRect, magnitude, color, external)
        if (before.none { SeaColour.matches(it, water) }) return
        t.getPixels(after, 0, w, 0, 0, w, h)
        for (i in after.indices) if (SeaColour.matches(before[i], water)) after[i] = before[i]
        t.setPixels(after, 0, w, 0, 0, w, h)
    }
}

internal object SeaColour {
    /** Whether [pixel] is the sea's colour. The tiles keep 5 or 6 bits per colour, so a step of that size still counts. */
    fun matches(pixel: Int, water: Int): Boolean =
        abs((pixel shr 16 and 0xFF) - (water shr 16 and 0xFF)) <= 8 &&
            abs((pixel shr 8 and 0xFF) - (water shr 8 and 0xFF)) <= 4 &&
            abs((pixel and 0xFF) - (water and 0xFF)) <= 8
}
