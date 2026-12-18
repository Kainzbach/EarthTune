// Diese Datei speichert das letzte Lied, die Stelle darin sowie Zufall und Wiederholen auf dem Handy.
package io.github.kainzbach.earthtune.playback

import android.content.Context

data class SavedPlayback(
    val songId: Long,
    val positionMs: Long,
    val shuffle: Boolean,
    val repeatMode: Int,
)

object PlaybackMemory {
    private const val PREFS = "playback_memory"
    private const val KEY_SONG = "song_id"
    private const val KEY_POSITION = "position_ms"
    private const val KEY_SHUFFLE = "shuffle"
    private const val KEY_REPEAT = "repeat_mode"

    fun save(context: Context, saved: SavedPlayback) {
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putLong(KEY_SONG, saved.songId)
            .putLong(KEY_POSITION, saved.positionMs)
            .putBoolean(KEY_SHUFFLE, saved.shuffle)
            .putInt(KEY_REPEAT, saved.repeatMode)
            .apply()
    }

    fun load(context: Context): SavedPlayback? {
        val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (!prefs.contains(KEY_SONG)) return null
        return SavedPlayback(
            songId = prefs.getLong(KEY_SONG, -1),
            positionMs = prefs.getLong(KEY_POSITION, 0),
            shuffle = prefs.getBoolean(KEY_SHUFFLE, false),
            repeatMode = prefs.getInt(KEY_REPEAT, 0),
        )
    }
}
