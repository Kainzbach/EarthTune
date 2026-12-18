// Diese Datei zeigt den großen Player: großes Cover, Titel, Fortschritt, Zufall, Zurück/Abspielen/Weiter, Wiederholen.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.kainzbach.earthtune.R
import io.github.kainzbach.earthtune.playback.PlayerConnection
import io.github.kainzbach.earthtune.tuning.TuningTarget

@Composable
fun PlayerScreen(connection: PlayerConnection, tone: TuningTarget, onClose: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.fillMaxSize().systemBarsPadding().padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onClose) {
                    Icon(Icons.Filled.KeyboardArrowDown, contentDescription = stringResource(R.string.close_player))
                }
            }
            Spacer(Modifier.height(16.dp))

            CoverImage(
                connection.artwork,
                Modifier.weight(1f, fill = false).aspectRatio(1f),
            )
            Spacer(Modifier.height(24.dp))

            Text(
                connection.currentTitle,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                connection.currentArtist,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(4.dp))
            EarthToneLabel(tone)
            Spacer(Modifier.height(16.dp))

            SongProgress(connection)
            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ShuffleButton(enabled = connection.shuffleEnabled, onClick = connection::toggleShuffle)
                IconButton(onClick = connection::previous, modifier = Modifier.size(56.dp)) {
                    Icon(
                        Icons.Filled.SkipPrevious,
                        contentDescription = stringResource(R.string.previous),
                        modifier = Modifier.size(36.dp),
                    )
                }
                FilledIconButton(onClick = connection::togglePlayPause, modifier = Modifier.size(72.dp)) {
                    Icon(
                        if (connection.isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = stringResource(if (connection.isPlaying) R.string.pause else R.string.play),
                        modifier = Modifier.size(40.dp),
                    )
                }
                IconButton(onClick = connection::next, modifier = Modifier.size(56.dp)) {
                    Icon(
                        Icons.Filled.SkipNext,
                        contentDescription = stringResource(R.string.next),
                        modifier = Modifier.size(36.dp),
                    )
                }
                RepeatButton(mode = connection.repeatMode, onClick = connection::cycleRepeat)
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
