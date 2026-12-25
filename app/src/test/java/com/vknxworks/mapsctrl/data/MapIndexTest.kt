package com.vknxworks.mapsctrl.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class MapIndexTest {
    private val root: File = Files.createTempDirectory("maps").toFile()
    private val maps = File(root, "maps").apply { mkdirs() }
    private val poi = File(root, "poi").apply { mkdirs() }
    private val copy = File(root, "safe/installed.json.copy")
    private val list = File(maps, "installed.json")
    private fun open() = MapIndex(maps, poi, copy)
    private fun map(path: String) = open().mapFile(path).writeText("mapsforge binary OSM and more")
    private val monaco = InstalledMap("europe/monaco", "Monaco", 29, 0, "2026-12-01", 5)

    @Test fun aDamagedListLosesNoMap() {
        map("europe/monaco"); map("imported/my_town")
        open().poiFile("europe/monaco").writeText("12345")
        for (bad in listOf("", "[{\"path\":", "\u0000\u0000")) {
            assertTrue(open().write(listOf(monaco)))
            list.writeText(bad)
            // From the copy, with the map that wasn't in the list.
            assertEquals(listOf("2026-12-01", null), open().read().sortedBy { it.path }.map { it.serverDate })
            for (f in listOf(list, copy)) f.writeText(bad)
            val all = open().read().sortedBy { it.path }
            assertEquals(listOf("europe/monaco", "imported/my_town"), all.map { it.path })
            assertEquals(listOf(5L, 0L), all.map { it.poiBytes })
            assertEquals(listOf(false, true), all.map { it.imported })
            // And it is a whole list again.
            assertEquals(all, open().read().sortedBy { it.path })
        }
    }

    @Test fun onlyRealMapsAreAdded() {
        File(maps, "europe~malta.map").writeText("half a page of something")
        File(maps, "europe~malta.map.part").writeText("mapsforge binary OSM")
        assertEquals(emptyList<InstalledMap>(), open().read())
        assertTrue(!list.exists())
    }

    @Test fun aMapThatIsGoneIsNotListed() {
        map("europe/monaco")
        open().write(listOf(monaco, monaco.copy(path = "europe/malta")))
        assertEquals(listOf(monaco), open().read())
    }
}
