// Diese Datei zeigt den Hauptbildschirm: Suchfeld oben, „Alle zufällig abspielen“ und die Liste der Lieder.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.kainzbach.earthtune.R
import io.github.kainzbach.earthtune.library.Song

@Composable
fun SongListScreen(
    songs: List<Song>?,
    query: String,
    onQueryChange: (String) -> Unit,
    currentSongId: Long?,
    modifier: Modifier = Modifier,
    onSongClick: (index: Int) -> Unit,
    onShuffleAll: () -> Unit,
) {
    Column(modifier = modifier.fillMaxSize()) {
        SongSearchBar(
            query = query,
            onQueryChange = onQueryChange,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        )
        when {
            songs == null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            songs.isEmpty() -> Box(Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
                Text(
                    stringResource(if (query.isBlank()) R.string.no_songs else R.string.no_results),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
            else -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                item { ShuffleAllButton(onClick = onShuffleAll) }
                itemsIndexed(songs, key = { _, song -> song.id }) { index, song ->
                    SongRow(
                        song = song,
                        isCurrent = song.id == currentSongId,
                        onClick = { onSongClick(index) },
                    )
                }
            }
        }
    }
}
