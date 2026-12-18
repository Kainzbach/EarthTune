// Diese Datei wandelt ein Lied in einen Eintrag um, den der Player abspielen kann.
package io.github.kainzbach.earthtune.library

import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata

fun Song.toMediaItem(): MediaItem =
    MediaItem.Builder()
        .setMediaId(id.toString())
        .setUri(uri)
        // Die Adresse wird zusätzlich hier mitgegeben, weil Media3 sie beim Übergeben an den Dienst entfernt.
        .setRequestMetadata(MediaItem.RequestMetadata.Builder().setMediaUri(uri).build())
        .setMediaMetadata(
            MediaMetadata.Builder()
                .setTitle(title)
                .setArtist(artist)
                .build()
        )
        .build()
