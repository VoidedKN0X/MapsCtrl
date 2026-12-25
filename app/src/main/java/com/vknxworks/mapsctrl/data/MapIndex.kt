package com.vknxworks.mapsctrl.data

import com.vknxworks.mapsctrl.data.crypto.LastGood
import kotlinx.serialization.json.Json
import java.io.File

/**
 * The list of the maps on the phone (`installed.json`), kept twice ([LastGood]). The map files themselves say more than
 * the list: one that is there and not in it, because the list was damaged or the app ended right after a download, is
 * added. So a list that can't be read never makes a map of gigabytes disappear.
 */
class MapIndex(private val mapsDir: File, private val poiDir: File, copy: File) {
    private val json = Json { ignoreUnknownKeys = true; prettyPrint = false }
    private val kept = LastGood(File(mapsDir, "installed.json"), copy) { parse(it) != null }

    private fun parse(bytes: ByteArray): List<InstalledMap>? = runCatching { json.decodeFromString<List<InstalledMap>>(bytes.decodeToString()) }.getOrNull()

    private fun fileKey(path: String) = path.replace('/', '~')
    fun mapFile(path: String) = File(mapsDir, fileKey(path) + ".map")
    fun poiFile(path: String) = File(poiDir, fileKey(path) + ".poi")

    fun read(): List<InstalledMap> {
        val found = kept.read()
        val listed = found.bytes?.let(::parse).orEmpty().filter { mapFile(it.path).exists() }
        val known = listed.mapTo(HashSet()) { mapFile(it.path).name }
        val more = mapsDir.listFiles().orEmpty().filter { it.name.endsWith(".map") && it.name !in known && isMap(it) }.map(::fromFile)
        val all = (listed + more).sortedBy { it.name.lowercase() }
        if (more.isNotEmpty() || found.state == LastGood.State.RESCUED) write(all)
        return all
    }

    fun write(list: List<InstalledMap>): Boolean = kept.write(json.encodeToString(list).encodeToByteArray())

    private fun fromFile(f: File): InstalledMap {
        val path = f.name.removeSuffix(".map").replace('~', '/')
        val poi = poiFile(path)
        // The server's date isn't known any more, so an update is offered.
        return InstalledMap(path, DirectoryIndex.displayName(path.substringAfterLast('/')), f.length(), if (poi.exists()) poi.length() else 0, null, f.lastModified(), path.startsWith("imported/"))
    }

    companion object {
        /** A Mapsforge map starts with this text. */
        fun isMap(f: File): Boolean = runCatching { f.inputStream().use { s -> String(s.readNBytes(20), Charsets.US_ASCII) } }.getOrNull() == "mapsforge binary OSM"
    }
}
