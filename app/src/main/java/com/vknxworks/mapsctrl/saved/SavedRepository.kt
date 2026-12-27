package com.vknxworks.mapsctrl.saved

import com.vknxworks.mapsctrl.data.ChosenFile
import android.content.Context
import android.net.Uri
import com.vknxworks.mapsctrl.data.crypto.DataKeyStore
import com.vknxworks.mapsctrl.data.crypto.Kept
import com.vknxworks.mapsctrl.data.crypto.KeptFile
import com.vknxworks.mapsctrl.geo.Geo
import com.vknxworks.mapsctrl.geo.LatLon
import com.vknxworks.mapsctrl.search.Place
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.io.IOException
import java.time.Instant
import java.util.UUID

/** How long a change that can't be saved is tried again: for a day, as long as the app runs. */
internal val KEEP_TRYING: List<Long> = listOf(300L, 1_000L, 4_000L, 15_000L, 60_000L) + List(288) { 300_000L }

@Serializable
data class SavedPlace(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val point: LatLon,
    val note: String = "",
    val tags: Map<String, String> = emptyMap(),
    val category: String? = null,
    val created: Long = System.currentTimeMillis(),
    /** [ROLE_HOME] or [ROLE_WORK] for the Home and Work shortcuts; at most one place has each. */
    val role: String? = null,
) {
    fun toPlace() = Place(name, point, tags, category, savedId = id)

    companion object {
        const val ROLE_HOME = "home"
        const val ROLE_WORK = "work"
    }
}

@Serializable
data class SavedTrack(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val segments: List<List<LatLon>>,
    /** Epoch millis per point, when recorded on this phone (same shape as [segments]). */
    val times: List<List<Long?>> = emptyList(),
    val created: Long = System.currentTimeMillis(),
    val visible: Boolean = true,
    /** Height per point in metres, when the GPX file had it (same shape as [segments]); empty otherwise. */
    val elevations: List<List<Float?>> = emptyList(),
) {
    val lengthMeters: Double get() = segments.sumOf { s -> s.zipWithNext().sumOf { (a, b) -> Geo.distance(a, b) } }

    /** The heights as one list along [segments] flattened, or empty when not every segment has them. */
    fun flatElevations(): List<Float?> =
        if (elevations.size == segments.size && elevations.indices.all { elevations[it].size == segments[it].size }) elevations.flatten() else emptyList()
}

@Serializable
internal data class SavedFile(
    val places: List<SavedPlace> = emptyList(),
    val tracks: List<SavedTrack> = emptyList(),
    /** Places you picked in search, newest first (kept in the same encrypted file). */
    val recent: List<Place> = emptyList(),
)

private val savedJson = Json { ignoreUnknownKeys = true }
private const val MAX_RECENT = 15

/** `saved.json` in [dir]. What was kept aside and opens again joins what was saved since; what is there now wins. */
internal fun savedFile(dir: File, keys: DataKeyStore) = KeptFile(
    dir, "saved.json", keys, SavedFile(),
    decode = { savedJson.decodeFromString(SavedFile.serializer(), it) },
    encode = { savedJson.encodeToString(SavedFile.serializer(), it) },
    merge = { now, older ->
        // At most one Home and one Work.
        val roles = now.places.mapNotNull { it.role }.toSet()
        SavedFile(
            places = now.places + older.places.filter { p -> now.places.none { it.id == p.id } }.map { if (it.role in roles) it.copy(role = null) else it },
            tracks = now.tracks + older.tracks.filter { t -> now.tracks.none { it.id == t.id } },
            recent = (now.recent + older.recent).distinctBy { it.name to it.point }.take(MAX_RECENT),
        )
    },
)

/**
 * Saved places and tracks, in one JSON file in private storage; GPX import and export.
 *
 * The file is encrypted at rest with the app's data key and never written unencrypted ([KeptFile], [Kept]). GPX files
 * stay ordinary GPX.
 */
class SavedRepository(private val context: Context, private val scope: CoroutineScope, keys: DataKeyStore, onNotSaved: () -> Unit) {
    private val _places = MutableStateFlow<List<SavedPlace>>(emptyList())
    val places: StateFlow<List<SavedPlace>> = _places
    private val _tracks = MutableStateFlow<List<SavedTrack>>(emptyList())
    val tracks: StateFlow<List<SavedTrack>> = _tracks
    private val _recent = MutableStateFlow<List<Place>>(emptyList())
    /** Places you picked in search, newest first. */
    val recent: StateFlow<List<Place>> = _recent

    private val kept = Kept(savedFile(context.filesDir, keys), SavedFile(), keys, scope, ::show, onNotSaved = onNotSaved, retries = KEEP_TRYING)

    /** The saved file has been read (or there is none). Until then [places] and [tracks] are still empty. */
    val ready: StateFlow<Boolean> = kept.ready

    /**
     * The saved file is encrypted and can't be opened (the key in the phone's secure storage is gone or
     * changed, or the file is damaged). The file is left exactly as it is, nothing is written while this is
     * true, and the app says what happened instead of showing an empty list.
     */
    val unreadable: StateFlow<Boolean> = kept.unreadable
    val mayStartEmpty: StateFlow<Boolean> = kept.mayStartEmpty

    init {
        kept.start()
    }

    private fun show(all: SavedFile) {
        _places.value = all.places
        _tracks.value = all.tracks
        _recent.value = all.recent
    }

    /** Tries to open the saved file again, after [unreadable]. */
    fun retry() = kept.retry()

    /** Keeps a saved file that can't be opened aside and starts empty. False: that didn't work, nothing changed. */
    suspend fun startEmpty(): Boolean = kept.startEmpty()

    suspend fun save(place: Place): SavedPlace {
        var sp = SavedPlace(name = place.name, point = place.point, tags = place.tags, category = place.category)
        kept.change { all ->
            all.places.firstOrNull { it.id == place.savedId }?.let { sp = it.copy(name = place.name) }
            all.copy(places = all.places.filterNot { it.id == sp.id } + sp)
        }
        return sp
    }

    suspend fun updatePlace(p: SavedPlace) {
        kept.change { all -> all.copy(places = all.places.map { if (it.id == p.id) p else it }) }
    }

    suspend fun deletePlace(id: String) {
        kept.change { all -> all.copy(places = all.places.filterNot { it.id == id }) }
    }

    /**
     * Makes [place] your Home or Work ([role]): it's saved first when it isn't yet, and the place that had the
     * role before loses it (it stays saved).
     */
    suspend fun setRole(place: Place, role: String) {
        kept.change { all ->
            val existing = all.places.firstOrNull { it.id == place.savedId }
                ?: all.places.firstOrNull { it.point == place.point && it.name == place.name }
            val target = existing ?: SavedPlace(name = place.name, point = place.point, tags = place.tags, category = place.category)
            all.copy(places = all.places.filterNot { it.id == target.id }.map { if (it.role == role) it.copy(role = null) else it } + target.copy(role = role))
        }
    }

    /** Takes the Home or Work role off a place (the place stays saved). */
    suspend fun clearRole(role: String) {
        kept.change { all -> all.copy(places = all.places.map { if (it.role == role) it.copy(role = null) else it }) }
    }

    /** A recent-search write waiting to happen (see [addRecent]). */
    private var recentWrite: Job? = null

    /**
     * Puts a place you picked in search at the top of the recent list (at most [MAX_RECENT]). The list shows the
     * change straight away; the file (all places and tracks, encrypted) is written [RECENT_WRITE_DELAY_MS] later,
     * once for several picks in a row, or sooner with any other change, [flushRecent] or [clearRecent].
     */
    suspend fun addRecent(place: Place) {
        val p = place.copy(savedId = null)
        val shown = kept.change(save = false) { all ->
            all.copy(recent = (listOf(p) + all.recent.filterNot { it.name == p.name && it.point == p.point }).take(MAX_RECENT))
        }
        if (!shown) return
        recentWrite?.cancel()
        recentWrite = scope.launch {
            delay(RECENT_WRITE_DELAY_MS)
            flushRecent()
        }
    }

    /** Writes a waiting recent-search change now (when the app goes to the background). */
    suspend fun flushRecent() = kept.flush()

    /** Forgets every recent search. */
    suspend fun clearRecent() {
        kept.change { it.copy(recent = emptyList()) }
    }

    /**
     * "Forgot PIN?" on the app lock: every saved place, track and recent search is gone from the disk when this
     * returns, also a file that can't be opened now and copies that were set aside (they could open again later,
     * without the lock). Throws when a file couldn't be deleted.
     */
    suspend fun wipe() = kept.wipe()

    suspend fun addTrack(t: SavedTrack) {
        kept.change { it.copy(tracks = it.tracks + t) }
    }

    suspend fun updateTrack(t: SavedTrack) {
        kept.change { all -> all.copy(tracks = all.tracks.map { if (it.id == t.id) t else it }) }
    }

    suspend fun deleteTrack(id: String) {
        kept.change { all -> all.copy(tracks = all.tracks.filterNot { it.id == id }) }
    }

    /** Imports a GPX file: waypoints become places, tracks and routes become tracks. Returns (places, tracks). */
    suspend fun importGpx(uri: Uri): Pair<Int, Int> {
        val data = withContext(Dispatchers.IO) {
            context.contentResolver.openInputStream(uri)?.use { input ->
                Gpx.read(
                    input,
                    trackName = { n -> context.getString(com.vknxworks.mapsctrl.R.string.gpx_track_n, n) },
                    routeName = { n -> context.getString(com.vknxworks.mapsctrl.R.string.gpx_route_n, n) },
                )
            }
        } ?: return 0 to 0
        val places = data.waypoints.map { w ->
            SavedPlace(name = w.name, point = w.point, note = w.description.orEmpty(), created = w.time?.toEpochMilli() ?: System.currentTimeMillis())
        }
        val tracks = data.tracks.map { t ->
            SavedTrack(name = t.name, segments = t.segments, times = t.times.map { s -> s.map { it?.toEpochMilli() } }, elevations = t.elevations)
        }
        if (!kept.change { it.copy(places = it.places + places, tracks = it.tracks + tracks) }) return 0 to 0
        return data.waypoints.size to data.tracks.size
    }

    /** The saved track [id], once they have been read; null when it isn't there or they can't be opened. */
    suspend fun track(id: String): SavedTrack? {
        kept.ready.first { it }
        return if (unreadable.value) null else _tracks.value.firstOrNull { it.id == id }
    }

    /** Writes all places and tracks, or [only] this track, as GPX. Throws when they can't be opened: a file without them would look whole. */
    suspend fun exportGpx(uri: Uri, only: SavedTrack? = null) = withContext(Dispatchers.IO) {
        kept.ready.first { it }
        if (only == null && unreadable.value) {
            ChosenFile.deleteIfEmpty(context.contentResolver, uri)
            throw IOException("the saved places can't be opened")
        }
        val places = if (only == null) _places.value else emptyList()
        val tracks = if (only == null) _tracks.value else listOf(only)
        val data = GpxData(
            waypoints = places.map { GpxWaypoint(it.point, it.name, it.note.ifBlank { null }, Instant.ofEpochMilli(it.created)) },
            tracks = tracks.map { t -> GpxTrack(t.name, t.segments, t.times.map { s -> s.map { ms -> ms?.let { Instant.ofEpochMilli(it) } } }, t.elevations) },
        )
        ChosenFile.write(context.contentResolver, uri) { out -> out.bufferedWriter().use { Gpx.write(it, data, "MapsCtrl") } }
    }

    private companion object {
        const val RECENT_WRITE_DELAY_MS = 5_000L
    }
}
