// Diese Datei zeigt den Fortschrittsbalken mit Zeit (z. B. 1:23 / 3:45). Ziehen am Balken spult.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import io.github.kainzbach.earthtune.playback.PlayerConnection
import kotlinx.coroutines.delay

@Composable
fun SongProgress(connection: PlayerConnection, modifier: Modifier = Modifier) {
    val duration = connection.durationMs
    var position by remember { mutableLongStateOf(0L) }
    var dragFraction by remember { mutableStateOf<Float?>(null) } // nicht null, solange der Finger zieht

    // Zweimal pro Sekunde die Stelle abfragen (nicht während des Ziehens)
    LaunchedEffect(connection) {
        while (true) {
            if (dragFraction == null) position = connection.currentPositionMs()
            delay(500)
        }
    }

    val fraction = dragFraction ?: if (duration > 0) (position.toFloat() / duration).coerceIn(0f, 1f) else 0f
    val shownPosition = if (dragFraction != null) (fraction * duration).toLong() else position

    Column(modifier = modifier.fillMaxWidth()) {
        Slider(
            value = fraction,
            onValueChange = { dragFraction = it },
            onValueChangeFinished = {
                val target = ((dragFraction ?: fraction) * duration).toLong()
                connection.seekTo(target)
                position = target
                dragFraction = null
            },
            enabled = duration > 0,
        )
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(formatTime(shownPosition), style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.weight(1f))
            Text(formatTime(duration), style = MaterialTheme.typography.labelMedium)
        }
    }
}
