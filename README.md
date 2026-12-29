# The Comics Oracle — KMP (Compose Multiplatform)

Kotlin Multiplatform + Compose Multiplatform rewrite of **The Comics Oracle** targeting **Android** and **iOS**.

## Architecture

| Layer | Android-only app | KMP app |
|---|---|---|
| Networking | Retrofit + OkHttp + Moshi | Ktor Client (`OkHttp` / `Darwin`) + `kotlinx.serialization` |
| DI | Hilt | Koin Multiplatform |
| Images | Glide | Coil 3 (`coil-network-ktor3`) |
| Navigation | AndroidX Navigation Compose | JetBrains Navigation Compose (type-safe routes) |
| ViewModel | HiltViewModel | Multiplatform `lifecycle-viewmodel-compose` + Koin |
| Video Player | Media3 ExoPlayer | `expect`/`actual` (`Media3` on Android, `AVPlayerViewController` on iOS) |
| Backend | `comicvineproxy` Cloud Function | Same `comicvineproxy` Cloud Function (no API key in client!) |

## Modules
* `:composeApp` — shared KMP & Compose Multiplatform code (`commonMain`, `androidMain`, `iosMain`)
* `:androidApp` — thin Android application shell (AGP 9 built-in Kotlin)
* `iosApp/` — SwiftUI host files (open in Xcode and link the `ComposeApp` framework built via Gradle)

### Inside `composeApp` (`commonMain`)
| Package | What it does |
|---|---|
| `ui` | Draws the home, character detail and video screens, and handles navigation |
| `theme` | App colors and styling |
| `viewmodel` | Decides what each screen shows when the user does something |
| `usecase` | One small job each: find characters, find videos, save or remove a favorite |
| `data/repository` | Fetches characters and videos through the API, and holds favorites in memory |
| `data/remote` | Talks to the `comicvineproxy` Cloud Function |
| `data/model` | Defines what a character, video and image contain |
| `di` | Koin setup that gives each class what it needs |
| `util` | Helpers, such as stripping HTML from text |

`androidMain` and `iosMain` hold only what differs per platform: the HTTP engine, the video player and platform DI.

## Build
The Android build needs `androidApp/google-services.json`, which is gitignored (see [Remaining Setup](#remaining-setup)).

```bash
# Android Debug APK
./gradlew :androidApp:assembleDebug

# Shared common & iOS Kotlin compilation check
./gradlew :composeApp:compileCommonMainKotlinMetadata :composeApp:compileKotlinIosSimulatorArm64
```

## Remaining Setup
1. **Firebase App Check:** The shared client sends the `X-Firebase-AppCheck` header when a token is available, and redacts it in logs.
   * **Android:** The code is in place (`FirebaseAppCheckTokenProvider` and `AppCheckInitializer` in `androidApp`), using the debug provider in debug builds and Play Integrity in release builds. Add your own `androidApp/google-services.json`, covering the application IDs `com.rwoods.thecomicsoracle.debug` and `com.rwoods.thecomicsoracle.release`.
   * **iOS:** Not implemented. `PlatformModule.ios.kt` uses `NoOpAppCheckTokenProvider`, so no token is sent. Replace it with an App Attest / Debug implementation and add `GoogleService-Info.plist`.
2. **Persistence:** Replace the in-memory `favorites` `MutableStateFlow` in `ComicsOracleRepositoryImpl` with Room KMP or SQLDelight. Until then, favorites are lost when the app closes.
3. **iOS Xcode project:** Install full Xcode from the App Store, create an iOS App target in `iosApp/` pointing to the existing Swift files, and add a Run Script phase executing `./gradlew :composeApp:embedAndSignAppleFrameworkForXcode`.
