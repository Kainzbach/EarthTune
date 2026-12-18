// Diese Datei wandelt Millisekunden in eine lesbare Zeit um, z. B. 3:45 oder 1:02:07.
package io.github.kainzbach.earthtune.ui

import java.util.Locale

fun formatTime(ms: Long): String {
    val totalSeconds = (ms.coerceAtLeast(0) / 1000)
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return if (hours > 0) String.format(Locale.ROOT, "%d:%02d:%02d", hours, minutes, seconds)
    else String.format(Locale.ROOT, "%d:%02d", minutes, seconds)
}
