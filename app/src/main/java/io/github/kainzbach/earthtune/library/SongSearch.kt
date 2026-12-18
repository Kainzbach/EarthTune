// Diese Datei filtert die Liederliste nach dem Suchtext (Titel oder Künstler, Groß-/Kleinschreibung egal).
package io.github.kainzbach.earthtune.library

object SongSearch {
    fun filter(songs: List<Song>, query: String): List<Song> {
        val q = query.trim()
        if (q.isEmpty()) return songs
        return songs.filter {
            it.title.contains(q, ignoreCase = true) || it.artist.contains(q, ignoreCase = true)
        }
    }
}
