// Diese Datei holt beim Start das zuletzt gespielte Lied an der gemerkten Stelle zurück (pausiert, spielt nicht von selbst los).
package io.github.kainzbach.earthtune.playback

import android.content.Context
import androidx.media3.common.Player
import io.github.kainzbach.earthtune.library.AudioPermission
import io.github.kainzbach.earthtune.library.MusicLibrary
import io.github.kainzbach.earthtune.library.toMediaItem

object PlaybackRestorer {

    suspend fun restore(context: Context, player: Player) {
        if (player.mediaItemCount > 0) return
        val saved = PlaybackMemory.load(context) ?: return
        if (!AudioPermission.isGranted(context)) return

        val songs = MusicLibrary.loadSongs(context)
        val index = songs.indexOfFirst { it.id == saved.songId }
        if (index < 0) return                 // Lied wurde inzwischen gelöscht
        if (player.mediaItemCount > 0) return // Nutzer hat in der Zwischenzeit schon etwas gestartet

        player.setMediaItems(songs.map { it.toMediaItem() }, index, saved.positionMs)
        player.shuffleModeEnabled = saved.shuffle
        player.repeatMode = saved.repeatMode
        player.prepare()
    }
}
