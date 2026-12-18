// Diese Datei beschreibt, was ein Lied für die App ist: Titel, Künstler, Länge und wo die Datei liegt.
package io.github.kainzbach.earthtune.library

import android.net.Uri

data class Song(
    val id: Long,
    val title: String,
    val artist: String,
    val durationMs: Long,
    val uri: Uri,
)
