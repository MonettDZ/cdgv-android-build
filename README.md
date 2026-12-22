# Splendid Life - Android

Android (WebView) port of the Splendid Life 27.0 desktop build (Electron + Cocos HTML5 game, Vietnamese localization).

- minSdk 29 (Android 10), targetSdk / compileSdk 37 (Android 17)
- Portrait, fully offline (no INTERNET permission)
- Game files: `app/src/main/assets/game/`

## Build on GitHub (no local setup)
1. Push this repo to GitHub.
2. Open the **Actions** tab > **Build APK** > wait for the run to finish.
3. Download `splendid-life-apk` from the run's Artifacts (contains `splendid-life-debug.apk`).

To publish a release: `git tag v27.0-1 && git push --tags`. The workflow attaches the APK to a GitHub Release.

## Build locally
Open this folder in Android Studio, install SDK platform "Android 17 (API 37)", then Build > Build APK(s).

## Notes
- The APK is debug-signed (sideload only). Play Store needs a real release keystore.
- Save data lives in the app's WebView localStorage; uninstalling clears it.
- Test on Android 10 (most likely WebGL/perf issues) and Android 17.
