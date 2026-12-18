// Diese Datei ist der Startpunkt der App: Sie öffnet die Oberfläche.
package io.github.kainzbach.earthtune

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.github.kainzbach.earthtune.ui.EarthTuneApp
import io.github.kainzbach.earthtune.ui.theme.EarthTuneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EarthTuneTheme {
                EarthTuneApp()
            }
        }
    }
}
