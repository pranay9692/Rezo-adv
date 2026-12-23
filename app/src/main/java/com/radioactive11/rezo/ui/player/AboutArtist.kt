package com.radioactive11.rezo.ui.player

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.radioactive11.rezo.AppGraph
import com.radioactive11.rezo.data.model.Artist
import com.radioactive11.rezo.data.model.TopSong
import com.radioactive11.rezo.data.model.toTrack
import kotlinx.coroutines.CancellationException

private suspend fun <T> orNull(load: suspend () -> T): T? = try {
    load()
} catch (e: CancellationException) {
    throw e
} catch (_: Exception) {
    null
}

/** Under the player: who made the song, their story and their top songs. */
@Composable
fun AboutArtist(artistId: String, modifier: Modifier = Modifier) {
    var artist by remember(artistId) { mutableStateOf<Artist?>(null) }
    var songs by remember(artistId) { mutableStateOf(emptyList<TopSong>()) }
    var expanded by remember(artistId) { mutableStateOf(false) }
    LaunchedEffect(artistId) {
        artist = orNull { AppGraph.api.artist(artistId) }
        songs = orNull { AppGraph.api.artistTopSongs(artistId) }.orEmpty().take(5)
    }
    val shown = artist ?: return
    Column(modifier.fillMaxWidth().navigationBarsPadding().padding(vertical = 24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("About " + shown.title, style = MaterialTheme.typography.titleLarge, color = Color.White)
        shown.bio?.takeIf { it.isNotBlank() }?.let {
            Text(
                it,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.7f),
                maxLines = if (expanded) Int.MAX_VALUE else 4,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.clickable { expanded = !expanded },
            )
        }
        if (songs.isNotEmpty()) Text("Popular songs", style = MaterialTheme.typography.titleMedium, color = Color.White)
        songs.forEachIndexed { i, song ->
            Text(
                "${i + 1}.  ${song.name}",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White,
                modifier = Modifier.fillMaxWidth().clickable {
                    AppGraph.player.play(songs.map { it.toTrack(artistId) }, i, from = shown.title)
                }.padding(vertical = 10.dp),
            )
        }
    }
}
