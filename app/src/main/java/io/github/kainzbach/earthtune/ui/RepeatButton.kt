// Diese Datei zeigt den Wiederholen-Knopf: grau = aus, farbig = alle Lieder, farbig mit „1“ = ein Lied.
package io.github.kainzbach.earthtune.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.media3.common.Player
import io.github.kainzbach.earthtune.R

@Composable
fun RepeatButton(mode: Int, onClick: () -> Unit) {
    val (icon, label) = when (mode) {
        Player.REPEAT_MODE_ONE -> Icons.Filled.RepeatOne to R.string.repeat_one
        Player.REPEAT_MODE_ALL -> Icons.Filled.Repeat to R.string.repeat_all
        else -> Icons.Filled.Repeat to R.string.repeat_off
    }
    IconButton(onClick = onClick) {
        Icon(
            icon,
            contentDescription = stringResource(label),
            tint = if (mode == Player.REPEAT_MODE_OFF) MaterialTheme.colorScheme.onSurfaceVariant
            else MaterialTheme.colorScheme.primary,
        )
    }
}
