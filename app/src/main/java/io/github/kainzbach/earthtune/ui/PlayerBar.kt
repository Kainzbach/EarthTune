// Diese Datei zeigt die Leiste unten mit dem aktuellen Lied, Zurück, Abspielen/Pause, Weiter und dem Erdton-Hinweis.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.kainzbach.earthtune.R
import io.github.kainzbach.earthtune.playback.PlayerConnection
import io.github.kainzbach.earthtune.tuning.EarthTone
import java.util.Locale

@Composable
fun PlayerBar(connection: PlayerConnection) {
    Surface(tonalElevation = 3.dp) {
        Row(
            modifier = Modifier.navigationBarsPadding().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    connection.currentTitle,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    stringResource(
                        R.string.earth_tone_active,
                        String.format(Locale.getDefault(), "%.4f", EarthTone.EARTH_A_HZ),
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            IconButton(onClick = connection::previous) {
                Icon(Icons.Filled.SkipPrevious, contentDescription = stringResource(R.string.previous))
            }
            IconButton(onClick = connection::togglePlayPause) {
                Icon(
                    if (connection.isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = stringResource(if (connection.isPlaying) R.string.pause else R.string.play),
                )
            }
            IconButton(onClick = connection::next) {
                Icon(Icons.Filled.SkipNext, contentDescription = stringResource(R.string.next))
            }
        }
    }
}
