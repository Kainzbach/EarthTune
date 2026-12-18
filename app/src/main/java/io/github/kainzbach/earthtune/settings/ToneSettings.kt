// Diese Datei speichert, welcher Ton in den Einstellungen gewählt ist (Standard: Erdjahr).
package io.github.kainzbach.earthtune.settings

import android.content.Context
import android.content.SharedPreferences
import io.github.kainzbach.earthtune.tuning.TuningTarget

object ToneSettings {
    private const val PREFS = "settings"
    const val KEY_TONE = "tuning_target"

    fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun load(context: Context): TuningTarget {
        val name = prefs(context).getString(KEY_TONE, null)
        return TuningTarget.entries.firstOrNull { it.name == name } ?: TuningTarget.EARTH_YEAR
    }

    fun save(context: Context, target: TuningTarget) {
        prefs(context).edit().putString(KEY_TONE, target.name).apply()
    }
}
