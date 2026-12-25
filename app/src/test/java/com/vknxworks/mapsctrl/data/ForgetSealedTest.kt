package com.vknxworks.mapsctrl.data

import com.vknxworks.mapsctrl.data.crypto.DataKeyStore
import com.vknxworks.mapsctrl.data.crypto.Kept
import com.vknxworks.mapsctrl.data.crypto.KeyWrapper
import com.vknxworks.mapsctrl.geo.LatLon
import com.vknxworks.mapsctrl.saved.SavedFile
import com.vknxworks.mapsctrl.saved.SavedPlace
import com.vknxworks.mapsctrl.saved.savedFile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.job
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.io.IOException
import java.nio.file.Files

/** "Forgot PIN?" with the saved places: nothing of them stays, the key included, and what comes after opens again. */
class ForgetSealedTest {
    private object Hardware : KeyWrapper {
        override fun wrap(plain: ByteArray) = plain.reversedArray()
        override fun unwrap(wrapped: ByteArray) = wrapped.reversedArray()
    }

    private lateinit var top: File
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @Before fun setUp() { top = Files.createTempDirectory("maps").toFile() }
    @After fun tearDown() {
        runBlocking { scope.coroutineContext.job.cancelAndJoin() }
        top.deleteRecursively()
    }

    private fun kept(dir: File, keys: DataKeyStore, show: (SavedFile) -> Unit = {}) =
        Kept(savedFile(dir, keys), SavedFile(), keys, scope, show).also { it.start() }

    private suspend fun Kept<SavedFile>.put(name: String) = change { it.copy(places = it.places + SavedPlace(name = name, point = LatLon(51.0, 3.0))) }

    /** What a new start of the app finds in [dir]. */
    private suspend fun found(dir: File): List<String> {
        var all = SavedFile()
        val k = kept(dir, DataKeyStore(dir, Hardware)) { all = it }
        withTimeout(10_000) { k.ready.first { it } }
        assertFalse(k.unreadable.value)
        return all.places.map { it.name }
    }

    @Test fun nothingStaysAndWhatIsSavedAfterItOpensAtTheNextStart() = runBlocking {
        val keys = DataKeyStore(top, Hardware)
        val k = kept(top, keys)
        assertTrue(k.put("Before"))
        assertEquals(listOf("Before"), found(top))
        assertTrue(forgetSealed(keys, k::wipe))
        assertEquals(emptyList<String>(), top.list()!!.toList())
        assertTrue(k.put("After"))
        assertEquals(listOf("After"), found(top))
    }

    @Test fun placesSavedDuringTheResetAreGoneOrOpenAtTheNextStart() = runBlocking {
        repeat(100) { round ->
            val dir = File(top, "r$round").apply { mkdirs() }
            val keys = DataKeyStore(dir, Hardware)
            val k = kept(dir, keys)
            k.put("Before")
            val saving = async(Dispatchers.IO) { repeat(10) { k.put("$it") } }
            assertTrue(forgetSealed(keys, k::wipe))
            saving.await()
            assertTrue(k.put("Last"))
            assertEquals("Last", found(dir).last())
        }
    }

    @Test fun aFileThatStaysKeepsTheKey() = runBlocking {
        val keys = DataKeyStore(top, Hardware)
        assertTrue(kept(top, keys).put("Here"))
        assertFalse(forgetSealed(keys, { throw IOException("stays") }))
        assertEquals(listOf("Here"), found(top))
    }
}
