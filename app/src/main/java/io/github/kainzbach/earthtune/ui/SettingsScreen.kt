// Diese Datei zeigt die Seite „Einstellungen“: Ton wählen und Infos über die App.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.kainzbach.earthtune.R
import io.github.kainzbach.earthtune.tuning.TuningTarget

@Composable
fun SettingsScreen(
    tone: TuningTarget,
    onToneChange: (TuningTarget) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        item { SectionHeader(stringResource(R.string.settings_tuning)) }
        items(TuningTarget.entries) { option ->
            ToneOptionRow(tone = option, selected = option == tone, onClick = { onToneChange(option) })
        }
        item { SectionHeader(stringResource(R.string.settings_about)) }
        item { AboutSection() }
    }
}
