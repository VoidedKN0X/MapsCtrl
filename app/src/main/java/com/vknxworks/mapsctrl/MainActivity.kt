package com.vknxworks.mapsctrl

import com.vknxworks.mapsctrl.ui.components.SettingsNotice
import com.vknxworks.mapsctrl.ui.lock.AppLock
import android.content.Intent
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vknxworks.mapsctrl.ui.lock.AppLockGate
import com.vknxworks.mapsctrl.ui.lock.SensitiveWindowEffect
import com.vknxworks.mapsctrl.ui.lock.lockCovering
import com.vknxworks.mapsctrl.ui.nav.AppRoot
import com.vknxworks.mapsctrl.ui.theme.MapsCtrlTheme

class MainActivity : ComponentActivity() {
    private val newFile = com.vknxworks.mapsctrl.data.NewFileAsked()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        newFile.restore(savedInstanceState)
        enableEdgeToEdge()
        handledIntents = savedInstanceState?.getStringArrayList("handled_intents").orEmpty()
        if (savedInstanceState == null || isNewIntent(intent)) {
            markHandled(intent)
            handle(intent)
        }
        // Hidden from screenshots until the saved settings say otherwise (and while the app lock covers it).
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        setContent {
            CtrlWindow(this) {
                AppRoot()
                if (AppLock.request == null) SettingsNotice(container.settings.safe)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        markHandled(intent)
        setIntent(intent)
        handle(intent)
    }

    // Intents already taken, kept across process death: a task whose process Android ended in the background comes
    // back with the intent that reopened it (a notification, a shortcut, a link) as its own, and that one must be
    // taken; one taken before the process ended must not be taken twice. Only a hash of each is kept.
    private var handledIntents: List<String> = emptyList()

    private fun intentKey(i: android.content.Intent): String {
        val raw = listOf(i.action, i.dataString, i.type, i.extras?.keySet()?.sorted()?.joinToString(",") { k -> "$k=${i.extras?.get(k)}" })
            .joinToString("|")
        return java.security.MessageDigest.getInstance("SHA-256").digest(raw.toByteArray()).joinToString("") { "%02x".format(it) }
    }

    private fun isNewIntent(i: android.content.Intent?): Boolean =
        i?.action != null && i.action != android.content.Intent.ACTION_MAIN && intentKey(i) !in handledIntents

    private fun markHandled(i: android.content.Intent?) {
        if (i != null) handledIntents = (handledIntents - intentKey(i) + intentKey(i)).takeLast(10)
    }

    override fun onSaveInstanceState(outState: android.os.Bundle) {
        super.onSaveInstanceState(outState)
        newFile.save(outState)
        outState.putStringArrayList("handled_intents", ArrayList(handledIntents))
    }

    /** "geo:" links from other apps: shown on the map (coordinates) or searched (a place name). */
    private fun handle(intent: Intent?) {
        val data = intent?.data ?: return
        if (intent.action == Intent.ACTION_VIEW && data.scheme == "geo") container.pendingGeo.value = data.toString()
    }

    @Deprecated("Deprecated in Java")
    override fun startActivityForResult(intent: Intent, requestCode: Int, options: Bundle?) {
        newFile.opened(intent)
        @Suppress("DEPRECATION")
        super.startActivityForResult(intent, requestCode, options)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        @Suppress("DEPRECATION")
        super.onActivityResult(requestCode, resultCode, data)
        val uri = newFile.result(data) ?: return
        val app = applicationContext
        container.appScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            // While the saved places can't be opened, that is all MapsCtrl shows: no page is there to write the file.
            container.saved.ready.first { it }
            if (container.saved.unreadable.value || container.settings.known() == null) {
                com.vknxworks.mapsctrl.data.ChosenFile.deleteIfEmpty(app.contentResolver, uri)
            }
        }
    }
}

@Composable
fun CtrlWindow(activity: ComponentActivity, content: @Composable () -> Unit) {
    val c = activity.container
    val dark = isSystemInDarkTheme()
    DisposableEffect(dark) {
        val bars = if (dark) SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        else SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
        activity.enableEdgeToEdge(statusBarStyle = bars, navigationBarStyle = bars)
        onDispose { }
    }
    // Read before the settings: once this is true, the settings read below are the saved ones.
    val loaded by c.settings.isLoaded.collectAsStateWithLifecycle()
    val settings by c.settings.settings.collectAsStateWithLifecycle()
    val nav by c.navigation.state.collectAsStateWithLifecycle()
    // "Hide in screenshots" and "Hide in recent apps" (both off by default); while the lock or a PIN screen is on
    // screen the window is always kept out of screenshots, and with the app lock on the Recents card is blank.
    val secure = !loaded || settings.hideScreenshots || lockCovering(c.vault)
    val blankRecents = settings.hideRecents || c.vault.enabled
    LaunchedEffect(secure, blankRecents) {
        if (secure) activity.window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        else activity.window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        activity.setRecentsScreenshotEnabled(!blankRecents)
    }
    // While a lock or PIN screen covers the app: no other apps' overlays on top, and hidden from apps that misuse
    // accessibility (real screen readers still work).
    SensitiveWindowEffect(enabled = lockCovering(c.vault), sensitiveData = true)
    // The screen stays on while navigating (when that's on in Settings).
    LaunchedEffect(nav != null, settings.keepScreenOn) {
        if (nav != null && settings.keepScreenOn) activity.window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        else activity.window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }
    // The lock covers only the screens: navigation, spoken directions, track recording and ETA sharing go on.
    MapsCtrlTheme(dark) { AppLockGate { content() } }
}
