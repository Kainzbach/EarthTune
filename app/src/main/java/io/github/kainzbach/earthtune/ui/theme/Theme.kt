// Diese Datei legt das Aussehen der App fest: dunkles Grün-Schema passend zum Entwurf.
package io.github.kainzbach.earthtune.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EarthColors = darkColorScheme(
    primary = EarthGreen,
    onPrimary = EarthNight,
    secondary = EarthMint,
    background = EarthNight,
    onBackground = EarthText,
    surface = EarthSurface,
    onSurface = EarthText,
    surfaceVariant = EarthSurfaceHigh,
    onSurfaceVariant = EarthMuted,
    // Ohne diese Werte nimmt Android seine lila Standardfarben (z. B. im Fortschrittsbalken und in der Leiste unten)
    secondaryContainer = EarthGreenDeep,
    onSecondaryContainer = EarthMint,
    surfaceContainerLowest = EarthNight,
    surfaceContainerLow = EarthSurface,
    surfaceContainer = EarthSurface,
    surfaceContainerHigh = EarthSurfaceHigh,
    surfaceContainerHighest = EarthSurfaceHigh,
)

@Composable
fun EarthTuneTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = EarthColors, content = content)
}
