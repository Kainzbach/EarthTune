// Diese Datei zeigt die Leiste ganz unten zum Wechseln zwischen „Lieder“ und „Einstellungen“.
package io.github.kainzbach.earthtune.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.kainzbach.earthtune.R

enum class AppTab { SONGS, SETTINGS }

@Composable
fun AppNavigationBar(current: AppTab, onSelect: (AppTab) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = current == AppTab.SONGS,
            onClick = { onSelect(AppTab.SONGS) },
            icon = { Icon(Icons.Filled.LibraryMusic, contentDescription = null) },
            label = { Text(stringResource(R.string.nav_songs)) },
        )
        NavigationBarItem(
            selected = current == AppTab.SETTINGS,
            onClick = { onSelect(AppTab.SETTINGS) },
            icon = { Icon(Icons.Filled.Settings, contentDescription = null) },
            label = { Text(stringResource(R.string.nav_settings)) },
        )
    }
}
