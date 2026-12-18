// Diese Datei baut die App zusammen: Seiten „Lieder“ und „Einstellungen“, Leiste unten und großer Player.
package io.github.kainzbach.earthtune.ui

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import io.github.kainzbach.earthtune.library.AudioPermission
import io.github.kainzbach.earthtune.library.MusicLibrary
import io.github.kainzbach.earthtune.library.Song
import io.github.kainzbach.earthtune.library.SongSearch
import io.github.kainzbach.earthtune.playback.PlayerConnection
import io.github.kainzbach.earthtune.settings.ToneSettings

@Composable
fun EarthTuneApp() {
    val context = LocalContext.current

    // Verbindung zum Musikdienst, solange die Oberfläche offen ist
    val connection = remember { PlayerConnection(context) }
    DisposableEffect(Unit) { onDispose { connection.release() } }

    // Berechtigung zum Lesen der Musik
    var hasPermission by remember { mutableStateOf(AudioPermission.isGranted(context)) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        hasPermission = AudioPermission.isGranted(context)
    }

    // Lieder laden, sobald die Berechtigung da ist
    var songs by remember { mutableStateOf<List<Song>?>(null) }
    LaunchedEffect(hasPermission) {
        if (hasPermission) songs = MusicLibrary.loadSongs(context)
    }

    // Suche
    var query by rememberSaveable { mutableStateOf("") }
    val shownSongs = remember(songs, query) { songs?.let { SongSearch.filter(it, query) } }

    // Gewählter Ton (der Musikdienst hört selbst auf Änderungen)
    var tone by remember { mutableStateOf(ToneSettings.load(context)) }

    // Seite und großer Player
    var tab by rememberSaveable { mutableStateOf(AppTab.SONGS) }
    var playerOpen by rememberSaveable { mutableStateOf(false) }
    val hasSong = connection.currentTitle.isNotEmpty()

    if (playerOpen && hasSong) {
        BackHandler { playerOpen = false }
        PlayerScreen(connection = connection, tone = tone, onClose = { playerOpen = false })
        return
    }

    // Zurück-Geste auf „Einstellungen“ führt zu „Lieder“
    BackHandler(enabled = tab == AppTab.SETTINGS) { tab = AppTab.SONGS }

    Scaffold(
        bottomBar = {
            Column {
                if (hasSong) PlayerBar(connection = connection, tone = tone, onOpen = { playerOpen = true })
                AppNavigationBar(current = tab, onSelect = { tab = it })
            }
        }
    ) { padding ->
        when {
            tab == AppTab.SETTINGS -> SettingsScreen(
                tone = tone,
                onToneChange = {
                    tone = it
                    ToneSettings.save(context, it)
                },
                modifier = Modifier.padding(padding),
            )
            !hasPermission -> PermissionScreen(
                modifier = Modifier.padding(padding),
                onRequest = { launcher.launch(AudioPermission.requestList()) },
            )
            else -> SongListScreen(
                songs = shownSongs,
                query = query,
                onQueryChange = { query = it },
                currentSongId = connection.currentSongId,
                modifier = Modifier.padding(padding),
                onSongClick = { index -> shownSongs?.let { connection.playSongs(it, index) } },
                onShuffleAll = { shownSongs?.let { connection.playShuffled(it) } },
            )
        }
    }
}
