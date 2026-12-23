package com.radioactive11.rezo.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.radioactive11.rezo.data.model.Track
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

// The person's choices, kept on the phone. Each is Compose state, so screens update as it changes.
object AppPrefs {
    private var store: SharedPreferences? = null
    private val json = Json { ignoreUnknownKeys = true }

    var theme by mutableStateOf("dark") // "dark", "light" or "phone"
        private set
    var accent by mutableStateOf(0)
        private set
    var lyricsSize by mutableStateOf(1) // 0 compact, 1 classic, 2 large
        private set
    var reduceMotion by mutableStateOf(false)
        private set
    var contrast by mutableStateOf(false)
        private set
    var christmas by mutableStateOf(false)
        private set
    var privateSession by mutableStateOf(false)
        private set
    var vocalBoost by mutableStateOf(false)
        private set
    var bassBoost by mutableStateOf(false)
        private set
    var recents by mutableStateOf<List<Track>>(emptyList())
        private set

    // Whether the Settings page is up.
    var showSettings by mutableStateOf(false)

    fun init(context: Context) {
        val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        store = prefs
        theme = prefs.getString("theme", "dark") ?: "dark"
        accent = prefs.getInt("accent", 0)
        lyricsSize = prefs.getInt("lyricsSize", 2)
        reduceMotion = prefs.getBoolean("reduceMotion", false)
        contrast = prefs.getBoolean("contrast", false)
        christmas = prefs.getBoolean("christmas", false)
        privateSession = prefs.getBoolean("privateSession", false)
        vocalBoost = prefs.getBoolean("vocalBoost", false)
        bassBoost = prefs.getBoolean("bassBoost", false)
        recents = runCatching {
            json.decodeFromString(ListSerializer(Track.serializer()), prefs.getString("recents", "[]") ?: "[]")
        }.getOrDefault(emptyList())
    }

    private fun edit(change: SharedPreferences.Editor.() -> Unit) {
        store?.edit()?.apply(change)?.apply()
    }

    fun chooseTheme(value: String) { theme = value; edit { putString("theme", value) } }
    fun chooseAccent(value: Int) { accent = value; edit { putInt("accent", value) } }
    fun chooseLyricsSize(value: Int) { lyricsSize = value; edit { putInt("lyricsSize", value) } }
    fun updateReduceMotion(on: Boolean) { reduceMotion = on; edit { putBoolean("reduceMotion", on) } }
    fun updateContrast(on: Boolean) { contrast = on; edit { putBoolean("contrast", on) } }
    fun updateChristmas(on: Boolean) { christmas = on; edit { putBoolean("christmas", on) } }
    fun updatePrivateSession(on: Boolean) { privateSession = on; edit { putBoolean("privateSession", on) } }
    fun updateVocalBoost(on: Boolean) { vocalBoost = on; edit { putBoolean("vocalBoost", on) } }
    fun updateBassBoost(on: Boolean) { bassBoost = on; edit { putBoolean("bassBoost", on) } }

    fun addRecent(track: Track) {
        if (privateSession) return
        // The stream link expires, so it isn't kept.
        saveRecents((listOf(track.copy(streamUrl = null)) + recents.filter { it.id != track.id }).take(30))
    }

    fun clearRecents() = saveRecents(emptyList())

    private fun saveRecents(next: List<Track>) {
        recents = next
        edit { putString("recents", json.encodeToString(ListSerializer(Track.serializer()), next)) }
    }
}
