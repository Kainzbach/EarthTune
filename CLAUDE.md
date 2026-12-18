<!-- Diese Datei erklärt einer KI (Claude), wie in diesem Projekt gearbeitet wird. -->
# Regeln für die Arbeit an EarthTune

## Zusammenarbeit
- **Nichts bauen oder ändern ohne ausdrückliches „GO“** des Besitzers (Kainzbach). Planen, fragen und erklären ist erlaubt.
- **Der Besitzer lädt alles selbst hoch.** Die KI pusht nie. Sie schickt Dateien und erklärt, wie man sie hochlädt.
- Antworten auf Deutsch, kurz, vollständig. Bei Prüfungen immer das ganze Projekt prüfen, nicht stückweise.
- Keine Passwörter, Tokens oder Signier-Schlüssel im Chat oder im Repo.

## Code
- **Eine Datei = eine Aufgabe.** Ganz oben steht ein deutscher Satz: „Diese Datei macht …“.
- Ordner nach Themen: `playback/`, `tuning/`, `library/`, `ui/`, später `effects/`, `settings/`.
- Paket: `io.github.kainzbach.earthtune`. Kotlin, Jetpack Compose, Media3. minSdk 26, targetSdk 35, JDK 17.
- Texte immer in `res/values` (Englisch) **und** `res/values-de` (Deutsch).
- Keine Gesundheits- oder Heilsversprechen zu 432 Hz in App oder Texten.

## Erdjahr-Ton (nicht ändern)
- Tropisches Jahr: 31.556.925,9747 s → Cis = 2³²/s ≈ 136,102207782957 Hz
- A = Cis · 2^(8/12) · 2 ≈ 432,097575619720 Hz → Faktor ≈ 0,982039944590272 (−31,375665 ct)
- Werte stehen in `tuning/EarthTone.kt` und werden dort aus der Formel berechnet.

## Bauen
- Kein Gradle-Wrapper im Repo. GitHub Actions (`.github/workflows/build.yml`) baut mit Gradle 8.11.1 die Test-APK.
