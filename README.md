# OldGPT

OldGPT is a lightweight Android WebView wrapper for opening ChatGPT on older Android devices.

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

## Build requirements

- Android Studio
- Android SDK Platform 35
- JDK 17
- Android Gradle Plugin 8.7.3 and compatible Gradle 8.9+
- Android 4.4 (API 19) or newer

Open the repository folder in Android Studio and sync the Gradle project. Then use **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

## Compatibility

OldGPT uses the Android System WebView installed on the device. It does not spoof a modern browser user-agent or bundle a replacement browser engine. ChatGPT may reject devices whose Android WebView is too old or no longer supported. Update Android System WebView and Chrome where the device allows it.

JavaScript and DOM storage are enabled because the ChatGPT website needs them. Local file access and mixed content are disabled, and the app does not expose a JavaScript-to-native bridge. HTTPS pages stay inside OldGPT; HTTP, telephone, and email links are handed to Android.

## License

GNU General Public License v2.0. See [LICENSE](LICENSE).
