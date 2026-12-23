package com.radioactive11.rezo.ui.discover

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.radioactive11.rezo.AppGraph
import com.radioactive11.rezo.data.model.AlbumResult
import com.radioactive11.rezo.data.model.Trending
import com.radioactive11.rezo.ui.components.Artwork
import com.radioactive11.rezo.ui.shell.LocalNavigator
import com.radioactive11.rezo.ui.shell.Route
import kotlinx.coroutines.CancellationException

private class Item(val name: String, val image: String?, val route: Route)

private val sections = listOf(
    "Moods and activities" to listOf("Chill", "Workout", "Party", "Romance", "Focus", "Sleep"),
    "Worldwide" to listOf("Bollywood", "Punjabi", "Tamil", "African", "Dutch", "Korean", "Latin", "Arabic"),
    "Decades" to listOf("90s hits", "2000s hits", "2010s hits"),
)

private suspend fun <T> orNull(load: suspend () -> T): T? = try {
    load()
} catch (e: CancellationException) {
    throw e
} catch (_: Exception) {
    null
}

private fun AlbumResult.item() = Item(title, image, Route.Album(amId, title))

/** The New tab: what's trending, film soundtracks, and albums by mood, country and decade. */
@Composable
fun DiscoverScreen() {
    var trending by remember { mutableStateOf<Trending?>(null) }
    var movies by remember { mutableStateOf(emptyList<AlbumResult>()) }
    var picked by remember { mutableStateOf("Bollywood") }
    var found by remember { mutableStateOf(emptyList<AlbumResult>()) }
    LaunchedEffect(Unit) {
        trending = orNull { AppGraph.api.trending() }
        movies = orNull { AppGraph.api.searchAlbums("original motion picture soundtrack") }.orEmpty()
    }
    LaunchedEffect(picked) {
        found = emptyList()
        found = orNull { AppGraph.api.searchAlbums(picked) }.orEmpty()
    }
    LazyColumn(Modifier.fillMaxSize().statusBarsPadding(), contentPadding = PaddingValues(vertical = 16.dp)) {
        item { Text("New", style = MaterialTheme.typography.displaySmall, modifier = Modifier.padding(horizontal = 16.dp)) }
        item {
            Rail("Updated playlists", trending?.playlists.orEmpty().map { Item(it.name, it.image, Route.TopPlaylist(it.amId, it.name)) })
        }
        item { Rail("Top albums", trending?.albums.orEmpty().map { Item(it.name, it.image, Route.Album(it.amId, it.name)) }) }
        item { Rail("Movie soundtracks", movies.map { it.item() }) }
        items(sections) { (title, choices) ->
            Column(Modifier.padding(top = 16.dp)) {
                Text(title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 16.dp))
                LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(choices) { FilterChip(selected = it == picked, onClick = { picked = it }, label = { Text(it) }) }
                }
            }
        }
        item { Rail(picked, found.map { it.item() }) }
    }
}

@Composable
private fun Rail(title: String, entries: List<Item>) {
    if (entries.isEmpty()) return
    val navigator = LocalNavigator.current
    Column(Modifier.padding(top = 24.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 16.dp))
        LazyRow(contentPadding = PaddingValues(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(entries) { entry ->
                Column(Modifier.width(160.dp).clickable { navigator.open(entry.route) }) {
                    Artwork(entry.image, null, Modifier.size(160.dp))
                    Text(entry.name, style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}
