// Diese Datei zeigt den kleinen Hinweis auf den gewählten Ton, z. B. „Erdjahr · 432,0976 Hz“.
package io.github.kainzbach.earthtune.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.kainzbach.earthtune.R
import io.github.kainzbach.earthtune.tuning.TuningTarget

@Composable
fun EarthToneLabel(tone: TuningTarget, modifier: Modifier = Modifier) {
    Text(
        stringResource(R.string.tone_label, stringResource(tone.nameRes()), tone.formattedHz()),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier,
    )
}
