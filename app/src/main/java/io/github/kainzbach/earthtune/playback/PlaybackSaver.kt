// Diese Datei entscheidet, wann gespeichert wird: bei Liedwechsel, Pause, Spulen, Zufall/Wiederholen und alle 10 Sekunden beim Abspielen.
package io.github.kainzbach.earthtune.playback

import android.content.Context
import androidx.media3.common.Player
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class PlaybackSaver(
    private val context: Context,
    private val player: Player,
    scope: CoroutineScope,
) : Player.Listener {

    init {
        player.addListener(this)
        scope.launch {
            while (isActive) {
                delay(10_000)
                if (player.isPlaying) save()
            }
        }
    }

    override fun onEvents(player: Player, events: Player.Events) {
        if (events.containsAny(
                Player.EVENT_MEDIA_ITEM_TRANSITION,
                Player.EVENT_IS_PLAYING_CHANGED,
                Player.EVENT_POSITION_DISCONTINUITY,
                Player.EVENT_SHUFFLE_MODE_ENABLED_CHANGED,
                Player.EVENT_REPEAT_MODE_CHANGED,
            )
        ) save()
    }

    fun save() {
        val songId = player.currentMediaItem?.mediaId?.toLongOrNull() ?: return
        PlaybackMemory.save(
            context,
            SavedPlayback(
                songId = songId,
                positionMs = player.currentPosition,
                shuffle = player.shuffleModeEnabled,
                repeatMode = player.repeatMode,
            ),
        )
    }
}
