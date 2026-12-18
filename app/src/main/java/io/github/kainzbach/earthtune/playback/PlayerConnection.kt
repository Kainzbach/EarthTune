// Diese Datei verbindet die Oberfläche mit dem Musikdienst: Befehle hin (Abspielen, Spulen, Zufall …), Zustand zurück.
package io.github.kainzbach.earthtune.playback

import android.content.ComponentName
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import io.github.kainzbach.earthtune.library.Song
import io.github.kainzbach.earthtune.library.toMediaItem
import kotlin.random.Random

class PlayerConnection(context: Context) {

    private var controller: MediaController? = null

    var isPlaying by mutableStateOf(false)
        private set
    var currentTitle by mutableStateOf("")
        private set
    var currentArtist by mutableStateOf("")
        private set
    var currentSongId by mutableStateOf<Long?>(null)
        private set
    var durationMs by mutableLongStateOf(0L)
        private set
    var shuffleEnabled by mutableStateOf(false)
        private set
    var repeatMode by mutableIntStateOf(Player.REPEAT_MODE_OFF)
        private set
    /** Cover-Bild aus der Musikdatei (oder null). */
    var artwork by mutableStateOf<ByteArray?>(null)
        private set

    private val listener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) = readState(player)
    }

    init {
        val token = SessionToken(context, ComponentName(context, PlaybackService::class.java))
        val future = MediaController.Builder(context, token).buildAsync()
        future.addListener({
            val c = runCatching { future.get() }.getOrNull() ?: return@addListener
            controller = c
            c.addListener(listener)
            readState(c) // sofort lesen, was gerade läuft (z. B. nach erneutem Öffnen der App)
        }, ContextCompat.getMainExecutor(context))
    }

    private fun readState(player: Player) {
        isPlaying = player.isPlaying
        val meta = player.mediaMetadata
        currentTitle = meta.title?.toString() ?: ""
        currentArtist = meta.artist?.toString() ?: ""
        currentSongId = player.currentMediaItem?.mediaId?.toLongOrNull()
        durationMs = player.duration.takeIf { it != C.TIME_UNSET && it > 0 } ?: 0L
        shuffleEnabled = player.shuffleModeEnabled
        repeatMode = player.repeatMode
        val newArtwork = meta.artworkData
        if (!newArtwork.contentEquals(artwork)) artwork = newArtwork
    }

    /** Spielt die Liste der Reihe nach ab, beginnend beim angetippten Lied. Zufall wird ausgeschaltet. */
    fun playSongs(songs: List<Song>, startIndex: Int) {
        val c = controller ?: return
        c.shuffleModeEnabled = false
        c.setMediaItems(songs.map { it.toMediaItem() }, startIndex, 0L)
        c.prepare()
        c.play()
    }

    /** Spielt alle Lieder der Liste in zufälliger Reihenfolge ab. */
    fun playShuffled(songs: List<Song>) {
        val c = controller ?: return
        if (songs.isEmpty()) return
        c.shuffleModeEnabled = true
        c.setMediaItems(songs.map { it.toMediaItem() }, Random.nextInt(songs.size), 0L)
        c.prepare()
        c.play()
    }

    fun togglePlayPause() {
        val c = controller ?: return
        if (c.isPlaying) c.pause() else c.play()
    }

    fun next() { controller?.seekToNext() }

    fun previous() { controller?.seekToPrevious() }

    fun currentPositionMs(): Long = controller?.currentPosition ?: 0L

    fun seekTo(positionMs: Long) { controller?.seekTo(positionMs) }

    fun toggleShuffle() {
        val c = controller ?: return
        c.shuffleModeEnabled = !c.shuffleModeEnabled
    }

    /** Wiederholen: aus → alle → ein Lied → aus */
    fun cycleRepeat() {
        val c = controller ?: return
        c.repeatMode = when (c.repeatMode) {
            Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
            Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
            else -> Player.REPEAT_MODE_OFF
        }
    }

    /** Verbindung trennen, wenn die Oberfläche geschlossen wird. Die Musik läuft im Dienst weiter. */
    fun release() {
        controller?.removeListener(listener)
        controller?.release()
        controller = null
    }
}
