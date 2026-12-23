package com.radioactive11.rezo.ui.tabs

import com.radioactive11.rezo.ui.components.FestiesDialog
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.radioactive11.rezo.AppGraph
import com.radioactive11.rezo.R
import com.radioactive11.rezo.data.AppPrefs
import com.radioactive11.rezo.player.SleepTimer
import com.radioactive11.rezo.player.SoundBoost
import com.radioactive11.rezo.ui.components.GlassCard
import kotlinx.coroutines.launch

// Change these to your own repository.
private const val REPO_URL = "https://github.com/pranay9692/Rezo-adv"
private const val UPDATE_URL = "$REPO_URL/releases/latest"

@Composable
fun SettingsOverlay() {
    val close = { AppPrefs.showSettings = false }
    var festies by remember { mutableStateOf(false) }
    if (festies) FestiesDialog { festies = false }
    BackHandler(onBack = close)
    val user by AppGraph.auth.user.collectAsStateWithLifecycle()
    val player by AppGraph.player.state.collectAsStateWithLifecycle()
    val links = LocalUriHandler.current
    val version = "Rezo 3.0, modified version by Pranay"

    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = close) { Icon(painterResource(R.drawable.ic_arrow_back), "Back") }
                Text("Settings", style = MaterialTheme.typography.headlineSmall)
            }

            GlassCard {
                SettingRow(user?.name ?: "Signed in", user?.email)
                SettingRow("Sign out", onClick = {
                    close()
                    AppGraph.scope.launch { AppGraph.auth.signOut() }
                })
            }

            Heading("Display")
            GlassCard {
                Choices("Theme", listOf("Dark", "Light", "Phone"), listOf("dark", "light", "phone").indexOf(AppPrefs.theme)) {
                    AppPrefs.chooseTheme(listOf("dark", "light", "phone")[it])
                }
                Toggle("Reduce motion", "Stops moving covers and animations", AppPrefs.reduceMotion, AppPrefs::updateReduceMotion)
                Choices("Lyrics", listOf("Classic", "Large", "Glassy"), AppPrefs.lyricsSize, AppPrefs::chooseLyricsSize)
                Toggle("Increase contrast", "Brighter secondary text and lines", AppPrefs.contrast, AppPrefs::updateContrast)
            }

            GlassCard {
                SettingRow("Festies", if (AppPrefs.christmas) "Christmas is on" else "Off", onClick = { festies = true })
            }

            Heading("Your week")
            GlassCard {
                SettingRow("Most played", AppPrefs.weekSummary(), onClick = {})
            }

            Heading("Sound and playback")
            GlassCard {
                Toggle("Vocal boost", null, AppPrefs.vocalBoost) {
                    AppPrefs.updateVocalBoost(it)
                    SoundBoost.refresh()
                }
                Toggle("Bass boost", null, AppPrefs.bassBoost) {
                    AppPrefs.updateBassBoost(it)
                    SoundBoost.refresh()
                }
                val timers = listOf<SleepTimer?>(null) + SleepTimer.entries
                Choices("Sleep timer", listOf("Off", "15 min", "30 min", "1 hour", "Song end"), timers.indexOf(player.sleepTimer)) {
                    AppGraph.player.setSleepTimer(timers[it])
                }
                Toggle("Private session", "Songs you play aren't added to Recently played", AppPrefs.privateSession, AppPrefs::updatePrivateSession)
            }

            Heading("App")
            GlassCard {
                SettingRow("Update app", "Opens the latest release", onClick = { links.openUri(UPDATE_URL) })
            }

            Heading("About")
            GlassCard {
                SettingRow(version, "Based on Rezo by radioactive11, GNU GPL v3")
                SettingRow("Source code", REPO_URL, onClick = { links.openUri(REPO_URL) })
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun Heading(text: String) {
    Text(text, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(start = 16.dp, top = 8.dp))
}

@Composable
private fun SettingRow(title: String, detail: String? = null, onClick: (() -> Unit)? = null) {
    val tap = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
    Column(
        Modifier.fillMaxWidth().then(tap).heightIn(min = 56.dp).padding(horizontal = 20.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge)
        if (detail != null) {
            Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun Toggle(title: String, detail: String?, on: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(end = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) { SettingRow(title, detail) }
        Switch(checked = on, onCheckedChange = onChange)
    }
}

@Composable
private fun Choices(title: String, names: List<String>, selected: Int, onPick: (Int) -> Unit) {
    Column(Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
        Text(title, style = MaterialTheme.typography.bodyLarge)
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            names.forEachIndexed { i, name ->
                FilterChip(selected = i == selected, onClick = { onPick(i) }, label = { Text(name) })
            }
        }
    }
}
