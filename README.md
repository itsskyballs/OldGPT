# OldGPT

OldGPT is a lightweight Android WebView wrapper for opening ChatGPT on older Android devices.

## Build

The project builds a debug APK with:

```sh
gradle --no-daemon :app:assembleDebug
```

Requirements:
- JDK 17
- Gradle 8.9
- Android SDK Platform 35

The GitHub Actions workflow builds the APK automatically on pushes to `main`. Download the **OldGPT-debug** artifact from the workflow run.

## Project structure

```
OldGPT/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/pususheen/lowpolychatgpt/MainActivity.java
│       └── res/
│           ├── layout/activity_main.xml
│           └── values/
│               ├── strings.xml
│               └── styles.xml
├── build.gradle
├── gradle.properties
└── settings.gradle
```

## Compatibility

- Minimum Android version: Android 4.4 (API 19).
- Uses the Android System WebView installed on the device; no replacement browser engine is bundled.
- ChatGPT may reject devices whose Android WebView is too old or unsupported. Update Android System WebView and Chrome where possible.
- JavaScript and DOM storage are enabled for the ChatGPT website. Local file access and mixed content are disabled, and no JavaScript-to-native bridge is exposed.
- HTTPS pages stay inside OldGPT. HTTP, telephone, and email links are handed to Android.

## License

GNU General Public License v2.0. See [LICENSE](LICENSE).
