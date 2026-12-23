package com.radioactive11.rezo.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.radioactive11.rezo.data.model.Track
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

@kotlinx.serialization.Serializable
data class Played(val artistId: String, val name: String, val image: String, val plays: Int)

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

    // "Made for you": the artists you played most in the last finished week.
    var madeForYou by mutableStateOf<List<Played>>(emptyList())
        private set
    private var weekPlays = emptyList<Played>()
    private var weekStart = 0L

    // Today as a day number, on the phone's own clock.
    fun today(): Long {
        val now = System.currentTimeMillis()
        return (now + java.util.TimeZone.getDefault().getOffset(now)) / 86_400_000
    }

    // Seven days after a week starts, its top artists become Made for you and a new week starts
    // that day. They stay until the next week replaces them.
    fun weekSummary(): String {
        if (weekStart == 0L) return "Play a few songs to start your week."
        val days = (7 - (today() - weekStart)).coerceAtLeast(0)
        val top = weekPlays.sortedByDescending { it.plays }.take(3).joinToString { "${it.name} (${it.plays})" }
        return "${top.ifEmpty { "No plays yet" }}. New Made for you in $days days."
    }

    fun rollWeek() {
        val today = today()
        if (weekStart == 0L) {
            weekStart = today
        } else if (today - weekStart >= 7) {
            if (weekPlays.isNotEmpty()) madeForYou = weekPlays.sortedByDescending { it.plays }.take(6)
            weekPlays = emptyList()
            weekStart = today
        }
        saveWeek()
    }

    private fun countPlay(track: Track) {
        rollWeek()
        val id = track.artistId ?: return
        val before = weekPlays.find { it.artistId == id }?.plays ?: 0
        weekPlays = weekPlays.filter { it.artistId != id } + Played(id, track.artist, track.image, before + 1)
        saveWeek()
    }

    private fun saveWeek() = edit {
        putLong("weekStart", weekStart)
        putString("weekPlays", json.encodeToString(ListSerializer(Played.serializer()), weekPlays))
        putString("madeForYou", json.encodeToString(ListSerializer(Played.serializer()), madeForYou))
    }

    private fun readPlayed(prefs: SharedPreferences, key: String): List<Played> = runCatching {
        json.decodeFromString(ListSerializer(Played.serializer()), prefs.getString(key, "[]") ?: "[]")
    }.getOrDefault(emptyList())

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
        weekStart = prefs.getLong("weekStart", 0L)
        weekPlays = readPlayed(prefs, "weekPlays")
        madeForYou = readPlayed(prefs, "madeForYou")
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
        countPlay(track)
        // The stream link expires, so it isn't kept.
        saveRecents((listOf(track.copy(streamUrl = null)) + recents.filter { it.id != track.id }).take(30))
    }

    fun clearRecents() = saveRecents(emptyList())

    private fun saveRecents(next: List<Track>) {
        recents = next
        edit { putString("recents", json.encodeToString(ListSerializer(Track.serializer()), next)) }
    }
}
