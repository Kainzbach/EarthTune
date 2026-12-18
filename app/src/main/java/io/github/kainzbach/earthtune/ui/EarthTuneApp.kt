// Diese Datei baut den Hauptbildschirm zusammen: Berechtigung prüfen, Liederliste und Player-Leiste.
package io.github.kainzbach.earthtune.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import io.github.kainzbach.earthtune.library.MusicLibrary
import io.github.kainzbach.earthtune.library.Song
import io.github.kainzbach.earthtune.playback.PlayerConnection

@Composable
fun EarthTuneApp() {
    val context = LocalContext.current

    // Verbindung zum Musikdienst, solange die Oberfläche offen ist
    val connection = remember { PlayerConnection(context) }
    DisposableEffect(Unit) { onDispose { connection.release() } }

    // Berechtigung zum Lesen der Musik
    val permissions = remember {
        buildList {
            add(
                if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_AUDIO
                else Manifest.permission.READ_EXTERNAL_STORAGE
            )
            if (Build.VERSION.SDK_INT >= 33) add(Manifest.permission.POST_NOTIFICATIONS)
        }.toTypedArray()
    }
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, permissions.first()) == PackageManager.PERMISSION_GRANTED
        )
    }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
        hasPermission = result[permissions.first()] == true
    }

    // Lieder laden, sobald die Berechtigung da ist
    var songs by remember { mutableStateOf<List<Song>?>(null) }
    LaunchedEffect(hasPermission) {
        if (hasPermission) songs = MusicLibrary.loadSongs(context)
    }

    Scaffold(
        bottomBar = {
            if (connection.currentTitle.isNotEmpty()) PlayerBar(connection)
        }
    ) { padding ->
        when {
            !hasPermission -> PermissionScreen(
                modifier = Modifier.padding(padding),
                onRequest = { launcher.launch(permissions) },
            )
            else -> SongListScreen(
                songs = songs,
                modifier = Modifier.padding(padding),
                onSongClick = { index -> songs?.let { connection.playSongs(it, index) } },
            )
        }
    }
}
