// Diese Datei zeigt den Zufall-Schalter im großen Player. Farbig = an, grau = aus.
package io.github.kainzbach.earthtune.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.kainzbach.earthtune.R

@Composable
fun ShuffleButton(enabled: Boolean, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            Icons.Filled.Shuffle,
            contentDescription = stringResource(if (enabled) R.string.shuffle_on else R.string.shuffle_off),
            tint = if (enabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
