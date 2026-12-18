// Diese Datei verschiebt die Tonhöhe des Players auf den gewählten Ton, ohne das Tempo zu ändern.
package io.github.kainzbach.earthtune.tuning

import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player

object PitchShifter {
    /** Stellt den Player auf den gewählten Ton: Tempo bleibt 1,0, nur die Tonhöhe ändert sich. */
    fun apply(player: Player, target: TuningTarget) {
        player.playbackParameters = PlaybackParameters(
            /* speed = */ 1f,
            /* pitch = */ target.pitchFactor.toFloat(),
        )
    }
}
