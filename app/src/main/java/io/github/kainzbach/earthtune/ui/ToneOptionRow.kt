// Diese Datei zeigt eine wählbare Zeile für einen Ton: Auswahlkreis, Name, Beschreibung und Hz-Zahl.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import io.github.kainzbach.earthtune.tuning.TuningTarget

@Composable
fun ToneOptionRow(tone: TuningTarget, selected: Boolean, onClick: () -> Unit) {
    ListItem(
        leadingContent = { RadioButton(selected = selected, onClick = null) },
        headlineContent = { Text(stringResource(tone.nameRes())) },
        supportingContent = { Text("${stringResource(tone.descriptionRes())} · ${tone.formattedHz()} Hz") },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        modifier = Modifier.selectable(selected = selected, onClick = onClick, role = Role.RadioButton),
    )
}
