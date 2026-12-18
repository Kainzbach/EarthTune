// Diese Datei ordnet jedem wählbaren Ton seinen Namen und seine Beschreibung zu und formatiert die Hz-Zahl.
package io.github.kainzbach.earthtune.ui

import io.github.kainzbach.earthtune.R
import io.github.kainzbach.earthtune.tuning.TuningTarget
import java.util.Locale

fun TuningTarget.nameRes(): Int = when (this) {
    TuningTarget.EARTH_YEAR -> R.string.tone_earth_year
    TuningTarget.EARTH_YEAR_SIDEREAL -> R.string.tone_sidereal
    TuningTarget.CONCERT -> R.string.tone_concert
}

fun TuningTarget.descriptionRes(): Int = when (this) {
    TuningTarget.EARTH_YEAR -> R.string.tone_earth_year_desc
    TuningTarget.EARTH_YEAR_SIDEREAL -> R.string.tone_sidereal_desc
    TuningTarget.CONCERT -> R.string.tone_concert_desc
}

/** 432,0976 bzw. 440 (ganze Zahlen ohne Nachkommastellen). */
fun TuningTarget.formattedHz(): String =
    if (frequencyHz % 1.0 == 0.0) frequencyHz.toInt().toString()
    else String.format(Locale.getDefault(), "%.4f", frequencyHz)
