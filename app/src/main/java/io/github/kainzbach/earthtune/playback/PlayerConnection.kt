// Diese Datei verbindet die Oberfläche mit dem Musikdienst: Abspielen, Pause, Weiter und der aktuelle Zustand.
package io.github.kainzbach.earthtune.playback

import android.content.ComponentName
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import io.github.kainzbach.earthtune.library.Song

class PlayerConnection(context: Context) {

    private var controller: MediaController? = null

    /** Wird gerade abgespielt? */
    var isPlaying by mutableStateOf(false)
        private set

    /** Titel und Künstler des aktuellen Liedes (leer, wenn nichts läuft). */
    var currentTitle by mutableStateOf("")
        private set
    var currentArtist by mutableStateOf("")
        private set

    private val listener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) {
            isPlaying = player.isPlaying
            currentTitle = player.mediaMetadata.title?.toString() ?: ""
            currentArtist = player.mediaMetadata.artist?.toString() ?: ""
        }
    }

    init {
        val token = SessionToken(context, ComponentName(context, PlaybackService::class.java))
        val future = MediaController.Builder(context, token).buildAsync()
        future.addListener({
            controller = future.get().also { it.addListener(listener) }
        }, ContextCompat.getMainExecutor(context))
    }

    /** Spielt die ganze Liste ab, beginnend bei dem angetippten Lied. */
    fun playSongs(songs: List<Song>, startIndex: Int) {
        val c = controller ?: return
        val items = songs.map { song ->
            MediaItem.Builder()
                .setMediaId(song.id.toString())
                .setUri(song.uri)
                .setRequestMetadata(
                    MediaItem.RequestMetadata.Builder().setMediaUri(song.uri).build()
                )
                .setMediaMetadata(
                    MediaMetadata.Builder()
                        .setTitle(song.title)
                        .setArtist(song.artist)
                        .build()
                )
                .build()
        }
        c.setMediaItems(items, startIndex, 0L)
        c.prepare()
        c.play()
    }

    fun togglePlayPause() {
        val c = controller ?: return
        if (c.isPlaying) c.pause() else c.play()
    }

    fun next() { controller?.seekToNext() }

    fun previous() { controller?.seekToPrevious() }

    /** Verbindung trennen, wenn die Oberfläche geschlossen wird. Die Musik läuft im Dienst weiter. */
    fun release() {
        controller?.removeListener(listener)
        controller?.release()
        controller = null
    }
}
