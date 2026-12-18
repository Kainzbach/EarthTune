// Diese Datei verschiebt die Tonhöhe des Players auf den Erdjahr-Ton, ohne das Tempo zu ändern.
package io.github.kainzbach.earthtune.tuning

import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player

object PitchShifter {
    /** Stellt den Player auf den Erdjahr-Ton: Tempo bleibt 1,0, Tonhöhe wird um den Erdton-Faktor verschoben. */
    fun applyEarthTone(player: Player) {
        player.playbackParameters = PlaybackParameters(
            /* speed = */ 1f,
            /* pitch = */ EarthTone.PITCH_FACTOR.toFloat(),
        )
    }
}
