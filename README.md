<!-- Diese Datei stellt das Projekt auf GitHub vor. -->
# EarthTune

**A local music player for Android that plays every song in the Earth year tone (A = 432.0976 Hz, after Hans Cousto).**

> ⚠️ **Pre-alpha.** This is an early test version. Expect bugs and missing features.

## What it does (version 0.1)

- Shows all songs stored on your phone, with search, length and cover
- Plays them, also in the background and on the lock screen
- Shuffle, repeat (all / one), progress bar with seeking
- Full-screen player
- Remembers the last song and position
- Shifts every song to the Earth year tone (A = 432.0976 Hz instead of 440 Hz)

## Planned

- Detecting the actual tuning of each song (many songs are not exactly at 440 Hz) and correcting it
- An editor with effects (slowed, sped up, reverb, bass, echo, muffled, lo-fi, 8D …), saved per song
- Other Cousto tones to choose from

## Where does 432.0976 Hz come from?

Hans Cousto ("Die Kosmische Oktave", 1984) turns the length of one Earth year into a tone:

| Step | Value |
|---|---|
| Tropical year | 31,556,925.9747 s |
| As a frequency, raised by 32 octaves (C♯) | 2³² ÷ 31,556,925.9747 s ≈ 136.1022 Hz |
| A, 8 semitones above C♯, one octave up | ≈ **432.0976 Hz** |
| Shift from 440 Hz | factor ≈ 0.98204, about −31.4 cent |

EarthTune is a music player with a tuning feature. It makes **no health or healing claims** about 432 Hz or the Earth tone. Use it because you like the sound.

## Built with AI

This project is developed together with an AI assistant (Claude by Anthropic). The AI writes most of the code; a human decides, tests and publishes every change.

## Install (test version)

1. Open the **Actions** tab of this repository
2. Open the newest successful run of **Build test APK**
3. Download **EarthTune-test-apk**, unzip it and install the APK on your phone

## Built on

Kotlin · Jetpack Compose · AndroidX Media3 (ExoPlayer)

## License

[GPL-3.0-or-later](LICENSE)
