// Diese Datei zeigt den Knopf „Alle zufällig abspielen“ über der Liederliste.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.kainzbach.earthtune.R

@Composable
fun ShuffleAllButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    TextButton(onClick = onClick, modifier = modifier.padding(horizontal = 8.dp)) {
        Icon(Icons.Filled.Shuffle, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(stringResource(R.string.shuffle_all))
    }
}
