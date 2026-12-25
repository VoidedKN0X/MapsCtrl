package com.vknxworks.mapsctrl.settings

import android.content.Context
import androidx.annotation.StringRes
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.vknxworks.mapsctrl.R
import com.vknxworks.mapsctrl.routing.Avoid
import com.vknxworks.mapsctrl.routing.TravelMode
import com.vknxworks.mapsctrl.routing.Units
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.io.File
import java.io.IOException

private val Context.appDataStore: DataStore<Preferences> by preferencesDataStore(name = "mapsctrl")

/** Map colours: follow the phone's dark theme, or always day / always night. */
enum class MapStyle(@StringRes val label: Int) {
    SYSTEM(R.string.map_style_system),
    DAY(R.string.map_style_day),
    NIGHT(R.string.map_style_night),
}

/**
 * How long MapsCtrl can be in the background before the app lock asks again (-1: only after a restart). Listed
 * from the strictest to the least strict, so a settings file can be checked by order.
 */
enum class LockTimeout(@StringRes val label: Int, val millis: Long) {
    IMMEDIATELY(R.string.lock_again_immediately, 0L),
    MINUTE_1(R.string.lock_again_1m, 60_000L),
    MINUTES_5(R.string.lock_again_5m, 5 * 60_000L),
    MINUTES_15(R.string.lock_again_15m, 15 * 60_000L),
    HOUR_1(R.string.lock_again_1h, 60 * 60_000L),
    RESTART(R.string.lock_again_restart, -1L),
}

data class AppSettings(
    val units: Units = Units.METRIC,
    val mapStyle: MapStyle = MapStyle.SYSTEM,
    val travelMode: TravelMode = TravelMode.CAR,
    val voice: Boolean = true,
    val speedCameras: Boolean = true,
    val speedLimit: Boolean = true,
    /** Download the search data (POI file) together with each map. */
    val withSearchData: Boolean = true,
    /** Share your ETA to an ntfy topic while navigating. Off until you set it up. */
    val ntfyEnabled: Boolean = false,
    val ntfyServer: String = "",
    val ntfyTopic: String = "",
    val keepScreenOn: Boolean = true,
    /** Where the map was last, so it opens there again. */
    val lastLat: Double = 50.8467,
    val lastLon: Double = 4.3525,
    val lastZoom: Float = 4f,
    val hideScreenshots: Boolean = false,
    /** "Hide in recent apps": the Recents view shows a blank card. Screenshots still work. */
    val hideRecents: Boolean = false,
    /** App lock: when it asks again after MapsCtrl was in the background. */
    val lockTimeout: LockTimeout = LockTimeout.IMMEDIATELY,
    /** Terrain shading on the map (needs elevation data from Downloads). */
    val hillshading: Boolean = false,
    /** Show the Transit mode (public transport from Transitous) in route planning. */
    val transitEnabled: Boolean = true,
    /** What routes avoid, where the travel mode's routing profile can (see RouteOptions). */
    val avoidTolls: Boolean = false,
    val avoidMotorways: Boolean = false,
    val avoidUnpaved: Boolean = false,
    val avoidFerries: Boolean = false,
    /** Warn while navigating when you go faster than the limit (on a moped: never above 25 km/h). */
    val overSpeedAlert: Boolean = false,
    /** How far above the limit (km/h) before the warning. */
    val overSpeedMargin: Int = 5,
    /** Keep the places you picked in search, for "Recent" on the search screen. */
    val keepRecentSearches: Boolean = true,
) {
    val avoid: Set<Avoid>
        get() = buildSet {
            if (avoidTolls) add(Avoid.TOLLS)
            if (avoidMotorways) add(Avoid.MOTORWAYS)
            if (avoidUnpaved) add(Avoid.UNPAVED)
            if (avoidFerries) add(Avoid.FERRIES)
        }

    fun withAvoid(a: Avoid, on: Boolean): AppSettings = when (a) {
        Avoid.TOLLS -> copy(avoidTolls = on)
        Avoid.MOTORWAYS -> copy(avoidMotorways = on)
        Avoid.UNPAVED -> copy(avoidUnpaved = on)
        Avoid.FERRIES -> copy(avoidFerries = on)
    }
}

class SettingsRepository(private val context: Context, scope: CoroutineScope) {
    private object K {
        val units = stringPreferencesKey("units")
        val mapStyle = stringPreferencesKey("map_style")
        val travelMode = stringPreferencesKey("travel_mode")
        val voice = booleanPreferencesKey("voice")
        val speedCameras = booleanPreferencesKey("speed_cameras")
        val speedLimit = booleanPreferencesKey("speed_limit")
        val withSearchData = booleanPreferencesKey("with_search_data")
        val ntfyEnabled = booleanPreferencesKey("ntfy_enabled")
        val ntfyServer = stringPreferencesKey("ntfy_server")
        val ntfyTopic = stringPreferencesKey("ntfy_topic")
        val keepScreenOn = booleanPreferencesKey("keep_screen_on")
        val lastLat = doublePreferencesKey("last_lat")
        val lastLon = doublePreferencesKey("last_lon")
        val lastZoom = floatPreferencesKey("last_zoom")
        val hideScreenshots = booleanPreferencesKey("hide_screenshots")
        val hideRecents = booleanPreferencesKey("hide_recents")
        val lockTimeout = stringPreferencesKey("lock_timeout")
        val hillshading = booleanPreferencesKey("hillshading")
        val transitEnabled = booleanPreferencesKey("transit_enabled")
        val avoidTolls = booleanPreferencesKey("avoid_tolls")
        val avoidMotorways = booleanPreferencesKey("avoid_motorways")
        val avoidUnpaved = booleanPreferencesKey("avoid_unpaved")
        val avoidFerries = booleanPreferencesKey("avoid_ferries")
        val overSpeedAlert = booleanPreferencesKey("over_speed_alert")
        val overSpeedMargin = intPreferencesKey("over_speed_margin")
        val keepRecentSearches = booleanPreferencesKey("keep_recent_searches")
    }

    /** The settings file. While it can't be read, nothing is sent to ntfy or Transitous, no search is remembered, and the speed warning is on. */
    val safe = SafePrefs(context.appDataStore, File(context.filesDir, "datastore/mapsctrl.preferences_pb")) {
        it[K.hideScreenshots] = true
        it[K.hideRecents] = true
        it[K.ntfyEnabled] = false
        it[K.transitEnabled] = false
        it[K.keepRecentSearches] = false
        it[K.overSpeedAlert] = true
    }

    private val prefs: Flow<Preferences> = safe.dataOrCautious

    private val current = MutableStateFlow(safe.cautious.toSettings())
    private val read = MutableStateFlow(false)

    /** The settings; the cautious ones ([safe]) until the saved ones have been read (see [isLoaded]). */
    val settings: StateFlow<AppSettings> = current

    /**
     * True once the saved settings have been read from storage. Always set after [settings] got its first saved
     * value, so whoever sees `true` here also sees the saved settings (the window stays hidden from screenshots
     * until then, so "Hide in screenshots" can't miss the first frames).
     */
    val isLoaded: StateFlow<Boolean> = read

    init {
        scope.launch {
            prefs.map { it.toSettings() }.collect { s ->
                current.value = s
                read.value = true
            }
        }
    }

    suspend fun loaded(): AppSettings = prefs.first().toSettings()

    /** The user's own settings, once they were read; null while they can't be. For whatever leaves the app, such as a settings file. */
    suspend fun known(): AppSettings? = prefs.first().takeIf { it !== safe.cautious }?.toSettings()

    private fun Preferences.toSettings() = AppSettings(
        units = enumOr(this[K.units], Units.METRIC),
        mapStyle = enumOr(this[K.mapStyle], MapStyle.SYSTEM),
        travelMode = enumOr(this[K.travelMode], TravelMode.CAR),
        voice = this[K.voice] ?: true,
        speedCameras = this[K.speedCameras] ?: true,
        speedLimit = this[K.speedLimit] ?: true,
        withSearchData = this[K.withSearchData] ?: true,
        ntfyEnabled = this[K.ntfyEnabled] ?: false,
        ntfyServer = this[K.ntfyServer] ?: "",
        ntfyTopic = this[K.ntfyTopic] ?: "",
        keepScreenOn = this[K.keepScreenOn] ?: true,
        lastLat = this[K.lastLat] ?: 50.8467,
        lastLon = this[K.lastLon] ?: 4.3525,
        lastZoom = this[K.lastZoom] ?: 4f,
        hideScreenshots = this[K.hideScreenshots] ?: false,
        hideRecents = this[K.hideRecents] ?: false,
        lockTimeout = enumOr(this[K.lockTimeout], LockTimeout.IMMEDIATELY),
        hillshading = this[K.hillshading] ?: false,
        transitEnabled = this[K.transitEnabled] ?: true,
        avoidTolls = this[K.avoidTolls] ?: false,
        avoidMotorways = this[K.avoidMotorways] ?: false,
        avoidUnpaved = this[K.avoidUnpaved] ?: false,
        avoidFerries = this[K.avoidFerries] ?: false,
        overSpeedAlert = this[K.overSpeedAlert] ?: false,
        overSpeedMargin = (this[K.overSpeedMargin] ?: 5).coerceIn(0, 20),
        keepRecentSearches = this[K.keepRecentSearches] ?: true,
    )

    /** Saves a change. False when that isn't possible: then nothing changed. */
    suspend fun update(transform: (AppSettings) -> AppSettings): Boolean {
        try {
            safe.edit { p ->
                val s = transform(p.toSettings())
                p[K.units] = s.units.name
                p[K.mapStyle] = s.mapStyle.name
                p[K.travelMode] = s.travelMode.name
                p[K.voice] = s.voice
                p[K.speedCameras] = s.speedCameras
                p[K.speedLimit] = s.speedLimit
                p[K.withSearchData] = s.withSearchData
                p[K.ntfyEnabled] = s.ntfyEnabled
                p[K.ntfyServer] = s.ntfyServer
                p[K.ntfyTopic] = s.ntfyTopic
                p[K.keepScreenOn] = s.keepScreenOn
                p[K.lastLat] = s.lastLat
                p[K.lastLon] = s.lastLon
                p[K.lastZoom] = s.lastZoom
                p[K.hideScreenshots] = s.hideScreenshots
                p[K.hideRecents] = s.hideRecents
                p[K.lockTimeout] = s.lockTimeout.name
                p[K.hillshading] = s.hillshading
                p[K.transitEnabled] = s.transitEnabled
                p[K.avoidTolls] = s.avoidTolls
                p[K.avoidMotorways] = s.avoidMotorways
                p[K.avoidUnpaved] = s.avoidUnpaved
                p[K.avoidFerries] = s.avoidFerries
                p[K.overSpeedAlert] = s.overSpeedAlert
                p[K.overSpeedMargin] = s.overSpeedMargin
                p[K.keepRecentSearches] = s.keepRecentSearches
            }
            return true
        } catch (_: IOException) {
            // The settings stay as they were.
            return false
        }
    }
}

private inline fun <reified E : Enum<E>> enumOr(name: String?, default: E): E =
    name?.let { n -> enumValues<E>().firstOrNull { it.name == n } } ?: default
