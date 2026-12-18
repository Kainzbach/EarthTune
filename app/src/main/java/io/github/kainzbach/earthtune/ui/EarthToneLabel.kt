// Diese Datei zeigt den kleinen Hinweis „Erdjahr · 432,0976 Hz“.
package io.github.kainzbach.earthtune.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.kainzbach.earthtune.R
import io.github.kainzbach.earthtune.tuning.EarthTone
import java.util.Locale

@Composable
fun EarthToneLabel(modifier: Modifier = Modifier) {
    Text(
        stringResource(
            R.string.earth_tone_active,
            String.format(Locale.getDefault(), "%.4f", EarthTone.EARTH_A_HZ),
        ),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier,
    )
}
