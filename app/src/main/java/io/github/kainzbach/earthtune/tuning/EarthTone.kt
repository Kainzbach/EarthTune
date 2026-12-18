// Diese Datei enthält die exakten Werte des Erdjahr-Tons nach Hans Cousto ("Die Kosmische Oktave").
package io.github.kainzbach.earthtune.tuning

import kotlin.math.log2
import kotlin.math.pow

object EarthTone {
    /** Standard-Kammerton A in Hz. */
    const val CONCERT_PITCH_HZ = 440.0

    /** Umlaufzeit der Erde um die Sonne (tropisches Jahr) in Sekunden, Coustos Originalwert. */
    const val EARTH_YEAR_SECONDS = 31_556_925.9747

    /** Erdjahr-Ton Cis: Umlaufzeit als Frequenz, 32 Oktaven höher. ≈ 136,102207782957 Hz */
    val EARTH_YEAR_CIS_HZ: Double = 2.0.pow(32) / EARTH_YEAR_SECONDS

    /** Daraus abgeleiteter Kammerton A (8 Halbtöne über Cis, eine Oktave höher). ≈ 432,097575619720 Hz */
    val EARTH_A_HZ: Double = EARTH_YEAR_CIS_HZ * 2.0.pow(8.0 / 12.0) * 2.0

    /** Faktor, um Musik von 440 Hz auf den Erdjahr-Ton zu verschieben. ≈ 0,982039944590272 */
    val PITCH_FACTOR: Double = EARTH_A_HZ / CONCERT_PITCH_HZ

    /** Verschiebung in Cent. ≈ −31,375665 */
    val CENTS: Double = 1200.0 * log2(PITCH_FACTOR)
}
