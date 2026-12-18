// Diese Datei ist der Musikdienst: Er spielt im Hintergrund weiter und zeigt die Steuerung in Benachrichtigung und Sperrbildschirm.
package io.github.kainzbach.earthtune.playback

import android.app.PendingIntent
import android.content.Intent
import android.content.SharedPreferences
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture
import io.github.kainzbach.earthtune.MainActivity
import io.github.kainzbach.earthtune.settings.ToneSettings
import io.github.kainzbach.earthtune.tuning.PitchShifter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class PlaybackService : MediaSessionService() {

    private var mediaSession: MediaSession? = null
    private var saver: PlaybackSaver? = null
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val toneListener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        if (key == ToneSettings.KEY_TONE) {
            mediaSession?.player?.let { PitchShifter.apply(it, ToneSettings.load(this)) }
        }
    }

    override fun onCreate() {
        super.onCreate()
        val player = ExoPlayer.Builder(this)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(C.USAGE_MEDIA)
                    .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
                    .build(),
                /* handleAudioFocus = */ true,
            )
            .setHandleAudioBecomingNoisy(true) // pausiert, wenn Kopfhörer abgezogen werden
            .build()

        // Gewählten Ton anwenden und bei jeder Änderung in den Einstellungen sofort umstellen
        PitchShifter.apply(player, ToneSettings.load(this))
        ToneSettings.prefs(this).registerOnSharedPreferenceChangeListener(toneListener)

        mediaSession = MediaSession.Builder(this, player)
            .setCallback(SessionCallback())
            .setSessionActivity(openAppIntent()) // Antippen der Benachrichtigung öffnet die App
            .build()

        saver = PlaybackSaver(this, player, scope)
        scope.launch { PlaybackRestorer.restore(this@PlaybackService, player) }
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? = mediaSession

    override fun onDestroy() {
        saver?.save()
        ToneSettings.prefs(this).unregisterOnSharedPreferenceChangeListener(toneListener)
        scope.cancel()
        mediaSession?.run {
            player.release()
            release()
        }
        mediaSession = null
        super.onDestroy()
    }

    private fun openAppIntent(): PendingIntent {
        val intent = Intent(this, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
        return PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
    }

    /**
     * Lieder kommen von der Oberfläche ohne Dateiadresse an (Media3 entfernt sie beim Übergeben).
     * Hier wird die Adresse aus den Zusatzdaten wieder eingesetzt.
     */
    private class SessionCallback : MediaSession.Callback {
        override fun onAddMediaItems(
            mediaSession: MediaSession,
            controller: MediaSession.ControllerInfo,
            mediaItems: MutableList<MediaItem>,
        ): ListenableFuture<MutableList<MediaItem>> {
            val resolved = mediaItems.map { item ->
                val uri = item.requestMetadata.mediaUri
                if (uri != null) item.buildUpon().setUri(uri).build() else item
            }.toMutableList()
            return Futures.immediateFuture(resolved)
        }
    }
}
