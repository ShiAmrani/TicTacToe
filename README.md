# Tic Tac Toe (A1)

Course 681180, assignment A1. Pair: Eliran & Shira.
Two players play Tic Tac Toe on one Android phone. Spec: [SPEC.md](SPEC.md).

## Build and run
You need Android Studio with the Android 37 SDK, and JDK 17 or newer for the command line
(it comes with Android Studio). The app runs on Android 7.0 (API 24) and newer.
```
./gradlew assembleDebug   # build the app
./gradlew test            # unit tests (game logic, board save/restore)
./gradlew lintDebug       # lint, including missing translations
```
Or open the project in Android Studio and press **Run** on an emulator or device.

## Features
- Kotlin, Jetpack Compose and Material 3 (light and dark mode)
- Shows whose turn it is (X starts)
- Detects win and draw, then shows **Play again**
- The game survives rotation (rememberSaveable)
- English and Hebrew, with right-to-left layout
- Works on small phones, tablets, landscape and font size 200%

## Screen recording (1–3 minutes)
<!-- TODO Eliran/Shira: paste the final video link here before tagging a1. Do not commit the video file. -->
**Video link:** _TODO – add link before tagging `a1`_
