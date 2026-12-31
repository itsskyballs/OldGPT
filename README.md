# OldGPT

OldGPT is a minimal Android wrapper for ChatGPT. It embeds Mozilla GeckoView instead of relying on the device's Android System WebView.

## Build

Requirements:
- JDK 17
- Gradle 8.9
- Android SDK Platform 35

Build an optimized release APK:

```sh
gradle --no-daemon :app:assembleRelease
```

GitHub Actions builds the release APK automatically on pushes to `main`. Download the **OldGPT-GeckoView-ARMv7** artifact from the successful workflow run.

## Compatibility and size

- Minimum Android version: Android 4.4 (API 19).
- GeckoView 118 is bundled in the APK; the device's System WebView is not used.
- The build targets 32-bit ARMv7 only to avoid bundling unused CPU architectures.
- This is a single-page wrapper: no tabs, bookmarks, history, downloads, extensions, or browser toolbar.
- GeckoView is a large native engine. Removing browser UI and other features reduces app overhead, but the engine itself remains the main part of the APK.
- ChatGPT may change its browser requirements; compatibility with every old Android device is not guaranteed.

## License

OldGPT source code is licensed under GNU GPL version 2 or (at your option) any later version. See [LICENSE](LICENSE).

GeckoView is a separate third-party dependency licensed under the Mozilla Public License 2.0. See [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
