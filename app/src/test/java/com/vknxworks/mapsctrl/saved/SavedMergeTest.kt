package com.vknxworks.mapsctrl.saved

import com.vknxworks.mapsctrl.data.crypto.DataKeyStore
import com.vknxworks.mapsctrl.data.crypto.KeyWrapper
import com.vknxworks.mapsctrl.data.crypto.SealedFile
import com.vknxworks.mapsctrl.geo.LatLon
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class SavedMergeTest {
    @get:Rule val folder = TemporaryFolder()

    private val keys by lazy {
        DataKeyStore(folder.root, object : KeyWrapper {
            override fun wrap(plain: ByteArray) = plain.reversedArray()
            override fun unwrap(wrapped: ByteArray) = wrapped.reversedArray()
        })
    }

    private fun place(id: String, role: String? = null) = SavedPlace(id = id, name = id, point = LatLon(1.0, 2.0), created = 1, role = role)
    private fun track(id: String) = SavedTrack(id = id, name = id, segments = emptyList(), created = 1)

    @Test fun `places and tracks set aside come back, with one Home and what is newer first`() {
        val file = File(folder.root, "saved.json")
        savedFile(folder.root, keys).save(SavedFile(listOf(place("a", "home"), place("b", "work")), listOf(track("t"))))
        file.renameTo(File(folder.root, "saved.json.unreadable"))
        savedFile(folder.root, keys).save(SavedFile(listOf(place("c", "home"), place("b")), listOf(track("u"))))
        val all = savedFile(folder.root, keys).load()!!
        assertEquals(listOf("c" to "home", "b" to null, "a" to null), all.places.map { it.id to it.role })
        assertEquals(listOf("u", "t"), all.tracks.map { it.id })
        assertTrue(SealedFile.isSealed(file))
        assertEquals(all, savedFile(folder.root, keys).load())
    }
}
