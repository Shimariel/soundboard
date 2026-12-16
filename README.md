# Soundboard

Kleine Android-Soundboard-App (Kotlin + Jetpack Compose): Raster aus Sound-Kacheln,
antippen spielt den Sound ab. Die mitgelieferten Sounds in `app/src/main/res/raw/`
sind selbst erzeugte Platzhalter — einfach durch eigene MP3/WAV-Dateien ersetzen und
die Liste in `MainActivity.kt` anpassen.

## Bauen

In Android Studio öffnen und synchronisieren, dann Run.

## Eigene Sounds hinzufügen

1. MP3/WAV nach `app/src/main/res/raw/` kopieren (Dateiname klein, ohne Leerzeichen).
2. In `SoundItem`-Liste in `MainActivity.kt` einen Eintrag mit Titel und `R.raw.<dateiname>` ergänzen.
