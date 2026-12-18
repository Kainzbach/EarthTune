// Diese Datei weiß, welche Berechtigung die App zum Lesen der Musik braucht, und prüft, ob sie erteilt ist.
package io.github.kainzbach.earthtune.library

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat

object AudioPermission {

    /** Ab Android 13 eigene Musik-Berechtigung, davor allgemeiner Speicherzugriff. */
    val readPermission: String
        get() = if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_AUDIO
        else Manifest.permission.READ_EXTERNAL_STORAGE

    /** Alles, was beim Start erfragt wird (ab Android 13 auch Benachrichtigungen). */
    fun requestList(): Array<String> = buildList {
        add(readPermission)
        if (Build.VERSION.SDK_INT >= 33) add(Manifest.permission.POST_NOTIFICATIONS)
    }.toTypedArray()

    fun isGranted(context: Context): Boolean =
        ContextCompat.checkSelfPermission(context, readPermission) == PackageManager.PERMISSION_GRANTED
}
