// Diese Datei listet die Töne auf, die man in den Einstellungen wählen kann.
package io.github.kainzbach.earthtune.tuning

enum class TuningTarget(val frequencyHz: Double) {
    /** Erdjahr (tropisch), Standard. 432,0976 Hz */
    EARTH_YEAR(EarthTone.EARTH_A_HZ),

    /** Erdjahr · Sternenjahr (siderisch). 432,0808 Hz */
    EARTH_YEAR_SIDEREAL(EarthTone.SIDEREAL_A_HZ),

    /** Konzertton, keine Verschiebung. 440 Hz */
    CONCERT(EarthTone.CONCERT_PITCH_HZ);

    /** Faktor für den Player, ausgehend von 440 Hz. */
    val pitchFactor: Double get() = frequencyHz / EarthTone.CONCERT_PITCH_HZ
}
