// Diese Datei zeigt „Über EarthTune“: Version, Link zum Quellcode, KI-Hinweis und Lizenz.
package io.github.kainzbach.earthtune.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import io.github.kainzbach.earthtune.R

private const val SOURCE_URL = "https://github.com/Kainzbach/EarthTune"

@Composable
fun AboutSection() {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val versionName = remember {
        runCatching { context.packageManager.getPackageInfo(context.packageName, 0).versionName }
            .getOrNull() ?: "?"
    }
    val colors = ListItemDefaults.colors(containerColor = Color.Transparent)

    Column {
        ListItem(
            headlineContent = { Text(stringResource(R.string.about_version)) },
            supportingContent = { Text(versionName) },
            colors = colors,
        )
        ListItem(
            headlineContent = { Text(stringResource(R.string.about_source)) },
            supportingContent = { Text(SOURCE_URL) },
            colors = colors,
            modifier = Modifier.clickable { uriHandler.openUri(SOURCE_URL) },
        )
        ListItem(
            headlineContent = { Text(stringResource(R.string.about_ai)) },
            supportingContent = { Text(stringResource(R.string.about_ai_detail)) },
            colors = colors,
        )
        ListItem(
            headlineContent = { Text(stringResource(R.string.about_license)) },
            supportingContent = { Text(stringResource(R.string.license_name)) },
            colors = colors,
        )
    }
}
