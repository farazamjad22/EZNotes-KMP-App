# EZNotes KMP

A simple, lightweight note-taking app built with **Kotlin Multiplatform** and **Jetpack Compose Multiplatform**. Write, edit, and organize your notes seamlessly across Android and iOS from a single codebase.

## Screenshots

### Android

<p align="center">
  <img src="screenshots/android_empty_state.png" width="220" alt="Android - Empty State"/>
  &nbsp;&nbsp;&nbsp;
  <img src="screenshots/android_add_note.png" width="220" alt="Android - Add Note"/>
  &nbsp;&nbsp;&nbsp;
  <img src="screenshots/android_home_screen.png" width="220" alt="Android - Home Screen"/>
</p>

### iOS

<p align="center">
  <img src="screenshots/ios_empty_state.png" width="220" alt="iOS - Empty State"/>
  &nbsp;&nbsp;&nbsp;
  <img src="screenshots/ios_add_note.png" width="220" alt="iOS - Add Note"/>
  &nbsp;&nbsp;&nbsp;
  <img src="screenshots/ios_home_screen.png" width="220" alt="iOS - Home Screen"/>
</p>

## Features

- **Create & Edit Notes** — Add new notes with a title and content, or tap an existing note to edit it.
- **Swipe to Delete** — Remove notes quickly with a swipe gesture and animated delete indicator.
- **Persistent Storage** — Notes are saved locally using Room Database so they survive app restarts.
- **Empty State UI** — Friendly prompt when there are no notes yet.
- **Material Design 3** — Clean, modern UI with a warm gold and cream color palette.
- **Cross-Platform** — Runs natively on both Android and iOS from shared Kotlin code.

## Tech Stack

| Layer | Library |
|---|---|
| UI | Compose Multiplatform 1.7.3, Material 3 |
| Navigation | Jetbrains Compose Navigation |
| Database | Room 2.7.0 + SQLite (bundled driver) |
| DI | Koin 4.0.2 |
| Async | Kotlin Coroutines 1.9.0 |
| Date/Time | kotlinx-datetime 0.6.1 |
| Language | Kotlin 2.1.0 |

## Project Structure

```
EZNotes KMP/
├── composeApp/
│   └── src/
│       ├── commonMain/          # Shared code (UI, data, DI)
│       │   └── com/eznotes/
│       │       ├── App.kt              # Navigation graph
│       │       ├── ui/
│       │       │   ├── home/           # Home screen + ViewModel
│       │       │   ├── addnote/        # Add/Edit screen + ViewModel
│       │       │   └── theme/          # Material 3 theme
│       │       ├── data/               # Room Entity, DAO, Database
│       │       └── di/                 # Koin modules
│       ├── androidMain/         # Android-specific (Activity, DB builder)
│       └── iosMain/             # iOS-specific (ViewController, DB builder)
├── iosApp/                      # Xcode project wrapper
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/libs.versions.toml   # Version catalog
```

## Architecture

The app follows **MVVM** with a clean separation of concerns:

- **View** — Compose screens observe state from ViewModels
- **ViewModel** — Manages UI state and communicates with the data layer
- **Data** — Room DAO provides reactive `Flow`-based access to a local SQLite database
- **DI** — Koin wires everything together with platform-specific database builders

## Getting Started

### Prerequisites

- **Android Studio** Ladybug or later (with KMP plugin)
- **Xcode** 15+ (for iOS)
- **JDK** 17+

### Run on Android

```bash
./gradlew :composeApp:assembleDebug
```

Or open the project in Android Studio and run the `composeApp` configuration.

### Run on iOS

1. Open `iosApp/iosApp.xcodeproj` in Xcode
2. Select a simulator or device
3. Build and run

## License

This project is open source. Feel free to use and modify it.
