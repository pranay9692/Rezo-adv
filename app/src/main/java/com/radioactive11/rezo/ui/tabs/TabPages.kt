package com.radioactive11.rezo.ui.tabs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.radioactive11.rezo.AppGraph
import com.radioactive11.rezo.data.AppPrefs
import com.radioactive11.rezo.data.api.ApiError
import com.radioactive11.rezo.data.model.Genre
import com.radioactive11.rezo.data.model.Track
import com.radioactive11.rezo.data.model.Trending
import com.radioactive11.rezo.data.model.TrendingAlbum
import com.radioactive11.rezo.data.model.TrendingPlaylist
import com.radioactive11.rezo.data.model.toTrack
import com.radioactive11.rezo.ui.components.AccountButton
import com.radioactive11.rezo.ui.components.Artwork
import com.radioactive11.rezo.ui.components.GlassCard
import com.radioactive11.rezo.ui.components.LocalToaster
import com.radioactive11.rezo.ui.search.GenreDirectory
import com.radioactive11.rezo.ui.shell.LocalNavigator
import com.radioactive11.rezo.ui.shell.Route
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

private val Edge = 20.dp
private val CardShape = RoundedCornerShape(18.dp)

data class Charts(
    val loading: Boolean = true,
    val trending: Trending? = null,
    val genres: List<Genre> = emptyList(),
)

// What Home, New and Radio show from the server: Apple's charts and the genre list.
class ChartsViewModel : ViewModel() {
    private val _state = MutableStateFlow(Charts())
    val state: StateFlow<Charts> = _state

    init {
        load()
    }

    fun load() {
        _state.value = _state.value.copy(loading = true)
        viewModelScope.launch {
            val trending = attempt { AppGraph.api.trending() }
            val genres = attempt { GenreDirectory.all() }
            _state.value = Charts(false, trending, genres.orEmpty())
        }
    }
}

private suspend fun <T> attempt(block: suspend () -> T): T? = try {
    block()
} catch (e: CancellationException) {
    throw e
} catch (_: ApiError) {
    null
}

// MARK: - Home

@Composable
fun HomeTab(modifier: Modifier = Modifier) {
    val model = viewModel { ChartsViewModel() }
    val charts by model.state.collectAsStateWithLifecycle()
    val library by AppGraph.library.state.collectAsStateWithLifecycle()
    val navigator = LocalNavigator.current
    val scope = rememberCoroutineScope()
    var filter by rememberSaveable { mutableStateOf(0) } // 0 All, 1 Music, 2 Playlists

    val playlists = library.playlists.filter { it.id !in library.hidden }
    val recents = AppPrefs.recents
    val mixes = recents.filter { it.artistId != null }.distinctBy { it.artistId }.take(8)

    Page("Home", modifier) {
        item {
            Row(Modifier.padding(horizontal = Edge), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Music", "Playlists").forEachIndexed { i, name ->
                    FilterChip(selected = filter == i, onClick = { filter = i }, label = { Text(name) }, shape = CircleShape)
                }
            }
        }
        if (filter != 1 && playlists.isNotEmpty()) {
            items(playlists.take(if (filter == 2) playlists.size else 8).chunked(2)) { pair ->
                Row(Modifier.padding(horizontal = 16.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pair.forEach { playlist ->
                        GlassCard(
                            Modifier.weight(1f).clip(RoundedCornerShape(28.dp))
                                .clickable { navigator.open(Route.Playlist(playlist.id, playlist.title)) },
                        ) {
                            Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Cover(playlist.coverImages.firstOrNull(), 44.dp, CircleShape)
                                Text(
                                    playlist.title,
                                    style = MaterialTheme.typography.labelLarge,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(start = 8.dp),
                                )
                            }
                        }
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
        if (filter == 2) return@Page
        if (mixes.isNotEmpty()) {
            item { Title("Your top mixes") }
            item {
                Shelf {
                    items(mixes, key = { it.id }) { track ->
                        Tile(track.image, "${track.artist} mix", "Artist radio", 150.dp) {
                            scope.launch {
                                val songs = attempt { AppGraph.catalog.artistRadio(track.artistId!!) }
                                if (!songs.isNullOrEmpty()) AppGraph.player.startList(songs, true, "${track.artist} mix")
                            }
                        }
                    }
                }
            }
        }
        if (recents.isNotEmpty()) {
            item { Title("Recently played") }
            item { SongShelf(recents.take(10), "Recently played") }
        }
        status(charts, model::load)
        charts.trending?.songs?.takeIf { it.isNotEmpty() }?.let { songs ->
            item { Title("Trending songs") }
            item { SongColumns(songs.map { it.toTrack() }, "Trending songs") }
        }
        charts.trending?.albums?.takeIf { it.isNotEmpty() }?.let { albums ->
            item { Title("Trending albums") }
            item { AlbumShelf(albums) }
        }
        charts.trending?.playlists?.takeIf { it.isNotEmpty() }?.let { lists ->
            item { Title("Explore charts") }
            item { PlaylistShelf(lists) }
        }
    }
}

// MARK: - New

@Composable
fun NewTab(modifier: Modifier = Modifier) {
    val model = viewModel { ChartsViewModel() }
    val charts by model.state.collectAsStateWithLifecycle()
    val navigator = LocalNavigator.current

    Page("New", modifier) {
        status(charts, model::load)
        charts.trending?.albums?.takeIf { it.isNotEmpty() }?.let { albums ->
            item {
                Shelf {
                    items(albums.take(6), key = { it.id }) { album ->
                        Tile(album.image, album.name, album.artistName, 300.dp) {
                            navigator.open(Route.Album(album.id, album.name))
                        }
                    }
                }
            }
        }
        charts.trending?.playlists?.takeIf { it.isNotEmpty() }?.let { lists ->
            item { Title("Top charts") }
            item { PlaylistShelf(lists) }
        }
        charts.trending?.songs?.takeIf { it.isNotEmpty() }?.let { songs ->
            item { Title("Best songs right now") }
            item { SongColumns(songs.map { it.toTrack() }, "Best songs right now") }
        }
        charts.trending?.albums?.drop(6)?.takeIf { it.isNotEmpty() }?.let { albums ->
            item { Title("More top albums") }
            item { AlbumShelf(albums) }
        }
        if (charts.genres.isNotEmpty()) {
            item { Title("More to explore") }
            item {
                GlassCard(Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        "Browse all genres",
                        modifier = Modifier.fillMaxWidth().clickable { navigator.open(Route.AllGenres) }.padding(20.dp),
                    )
                }
            }
        }
    }
}

// MARK: - Radio

@Composable
fun RadioTab(modifier: Modifier = Modifier) {
    val model = viewModel { ChartsViewModel() }
    val charts by model.state.collectAsStateWithLifecycle()
    val library by AppGraph.library.state.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val toaster = LocalToaster.current
    var tuning by rememberSaveable { mutableStateOf<String?>(null) }
    // A page closed while tuning shouldn't stay stuck on it.
    LaunchedEffect(Unit) { tuning = null }

    fun tune(name: String, load: suspend () -> List<Track>) {
        if (tuning != null) return
        tuning = name
        scope.launch {
            val songs = attempt(load)
            tuning = null
            if (songs.isNullOrEmpty()) {
                toaster.show("Couldn’t start $name radio")
            } else {
                AppGraph.player.startList(songs.shuffled(), false, "$name radio")
            }
        }
    }

    Page("Radio", modifier) {
        tuning?.let { item { Text("Starting $it radio…", modifier = Modifier.padding(horizontal = Edge)) } }
        status(charts, model::load)
        charts.trending?.playlists?.takeIf { it.isNotEmpty() }?.let { lists ->
            item { Title("Countries and charts") }
            item {
                Shelf {
                    items(lists, key = { it.id }) { list ->
                        Tile(list.image, list.name, "Radio", 150.dp) {
                            tune(list.name) { AppGraph.api.topPlaylist(list.id).tracks.orEmpty().map { it.toTrack() } }
                        }
                    }
                }
            }
        }
        if (library.artists.isNotEmpty()) {
            item { Title("Your artists") }
            item {
                Shelf {
                    items(library.artists, key = { it.amId }) { artist ->
                        Tile(artist.image, artist.title, "Radio", 120.dp, CircleShape) {
                            tune(artist.title) { AppGraph.catalog.artistRadio(artist.amId) }
                        }
                    }
                }
            }
        }
        if (charts.genres.isNotEmpty()) {
            item { Title("Genres") }
            items(charts.genres.chunked(2)) { pair ->
                Row(Modifier.padding(horizontal = 16.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pair.forEach { genre ->
                        GlassCard(
                            Modifier.weight(1f).clip(RoundedCornerShape(28.dp)).clickable {
                                tune(genre.name) {
                                    // A few songs from several of the genre's top albums.
                                    AppGraph.api.genreChart(genre.id).albums.orEmpty().shuffled().take(5)
                                        .flatMap { attempt { AppGraph.catalog.albumTracks(it.id) }.orEmpty().shuffled().take(4) }
                                }
                            },
                        ) {
                            Text(genre.name, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(18.dp))
                        }
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

// MARK: - Shared pieces

@Composable
private fun Page(title: String, modifier: Modifier, content: LazyListScope.() -> Unit) {
    val user by AppGraph.auth.user.collectAsStateWithLifecycle()
    Column(modifier.fillMaxSize().statusBarsPadding()) {
        Row(Modifier.padding(start = Edge, end = 8.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(title, style = MaterialTheme.typography.headlineLarge, modifier = Modifier.weight(1f))
            AccountButton(
                name = user?.name,
                email = user?.email,
                photoUrl = null,
                onLogOut = {},
            )
        }
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(top = 8.dp, bottom = 32.dp), content = content)
    }
}

private fun LazyListScope.status(charts: Charts, retry: () -> Unit) {
    if (charts.loading) {
        item { Box(Modifier.fillMaxWidth().padding(32.dp), Alignment.Center) { CircularProgressIndicator() } }
    } else if (charts.trending == null) {
        item {
            TextButton(onClick = retry, modifier = Modifier.padding(horizontal = 8.dp)) { Text("Couldn’t load. Try again") }
        }
    }
}

@Composable
private fun Title(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier.padding(start = Edge, end = Edge, top = 24.dp, bottom = 10.dp),
    )
}

@Composable
private fun Shelf(content: LazyListScope.() -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = Edge),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        content = content,
    )
}

@Composable
private fun Cover(url: String?, size: Dp, shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(10.dp)) {
    Artwork(url, contentDescription = null, modifier = Modifier.size(size), shape = shape)
}

@Composable
private fun Tile(
    image: String?,
    title: String,
    detail: String,
    width: Dp,
    shape: androidx.compose.ui.graphics.Shape = CardShape,
    onClick: () -> Unit,
) {
    Column(Modifier.width(width).clip(CardShape).clickable(onClick = onClick)) {
        Artwork(image, contentDescription = null, modifier = Modifier.fillMaxWidth().aspectRatio(1f), shape = shape)
        Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(top = 6.dp))
        Text(
            detail,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun AlbumShelf(albums: List<TrendingAlbum>) {
    val navigator = LocalNavigator.current
    Shelf {
        items(albums, key = { it.id }) { album ->
            Tile(album.image, album.name, album.artistName, 160.dp) { navigator.open(Route.Album(album.id, album.name)) }
        }
    }
}

@Composable
private fun PlaylistShelf(lists: List<TrendingPlaylist>) {
    val navigator = LocalNavigator.current
    Shelf {
        items(lists, key = { it.id }) { list ->
            Tile(list.image, list.name, list.curatorName ?: "Chart", 160.dp) {
                navigator.open(Route.TopPlaylist(list.id, list.name))
            }
        }
    }
}

@Composable
private fun SongShelf(songs: List<Track>, from: String) {
    Shelf {
        items(songs.size) { i ->
            Tile(songs[i].image, songs[i].title, songs[i].artist, 130.dp) { AppGraph.player.play(songs, i, from) }
        }
    }
}

// Four rows to a column, swiped sideways.
@Composable
private fun SongColumns(songs: List<Track>, from: String) {
    LazyHorizontalGrid(
        rows = GridCells.Fixed(4),
        modifier = Modifier.fillMaxWidth().height(256.dp),
        contentPadding = PaddingValues(horizontal = Edge),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        itemsIndexed(songs) { i, song ->
            Row(
                Modifier.width(300.dp).clickable { AppGraph.player.play(songs, i, from) },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Cover(song.image, 52.dp)
                Column(Modifier.padding(start = 12.dp)) {
                    Text(song.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(
                        song.artist,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}
