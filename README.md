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

## Build
```bash
# Android Debug APK
./gradlew :androidApp:assembleDebug

# Shared common & iOS Kotlin compilation check
./gradlew :composeApp:compileCommonMainKotlinMetadata :composeApp:compileKotlinIosSimulatorArm64
```

## Remaining Setup
1. **Firebase App Check (iOS):** Replace `NoOpAppCheckTokenProvider` in `composeApp/src/iosMain/.../PlatformModule.ios.kt` with a real `AppCheckTokenProvider` (App Attest / Debug with `GoogleService-Info.plist`). Until then, iOS requests are sent without the `X-Firebase-AppCheck` header. Android is done: `androidApp` provides `FirebaseAppCheckTokenProvider` through Koin in `ComicsOracleApplication` (Play Integrity in release, Debug provider in debug).
2. **Persistence:** Replace the in-memory `favorites` `MutableStateFlow` in `ComicsOracleRepositoryImpl` with Room KMP or SQLDelight.
3. **iOS Xcode project:** Install full Xcode from the App Store, create an iOS App target in `iosApp/` pointing to the existing Swift files, and add a Run Script phase executing `./gradlew :composeApp:embedAndSignAppleFrameworkForXcode`.
