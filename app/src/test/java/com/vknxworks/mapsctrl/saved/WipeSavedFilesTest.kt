package com.vknxworks.mapsctrl.saved

import com.vknxworks.mapsctrl.data.crypto.KeptFile
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class WipeSavedFilesTest {
    @get:Rule val folder = TemporaryFolder()

    @Test fun `places go with every copy, downloaded data stays`() {
        val names = listOf("saved.json", "saved.json.tmp", "saved.json.unreadable", "saved.json.unreadable.1700000000000")
        (names + listOf("data.key", "installed.json")).forEach { folder.newFile(it).writeText("made up") }
        folder.newFolder("maps")
        KeptFile.wipe(folder.root, "saved.json")
        assertEquals(listOf("data.key", "installed.json", "maps"), folder.root.list()!!.sorted())
    }
}
