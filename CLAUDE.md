# Tic Tac Toe (A1)
Android app for course 681180. The spec is SPEC.md: read it before you write code.
The full assignment brief is docs/a1-brief.md. If you and the brief disagree, the brief wins.

## Stack
Kotlin 2.x, Jetpack Compose, Material 3. One module: app.
Versions only in gradle/libs.versions.toml.

## Commands
./gradlew assembleDebug
./gradlew test
./gradlew lintDebug

## UI rules
- GameScreen holds the state (rememberSaveable); GameContent is stateless and only
  gets the game and callbacks. Previews call GameContent, never a copy of the layout.
- Every preview uses @ThemePreviews (ui/preview/ThemePreviews.kt).
- Every string in values/strings.xml also exists in values-iw/strings.xml, same format args.
- No fixed cell sizes like 96.dp. The board uses weight + aspectRatio(1f) and must fit
  landscape, 320dp width and font 200%.

## Never
- XML layouts, Fragments, AppCompat
- Material 2 components
- hard-coded versions, or user-visible strings outside res/values/strings.xml
- anything not in SPEC.md: libraries, permissions, extra screens, features
- commit or push without being asked

## Kotlin rules
- No `!!`. Handle the null or change the type.
- Models are data classes; states are sealed.
- Errors are values or specific exceptions, never swallowed.
- No GlobalScope, runBlocking or raw threads.
- Game logic is plain Kotlin with no Android imports, so it can be unit tested.

## Rules from REVIEW_LOG
- Tests cover the edge cases of every rule: the last possible move and input outside the allowed range. (log 4)
- A model checks its own invariants in init with require, and a test covers each check. (log 5)
- Delete template leftovers (example tests, sample code) once the real code exists; every file in the repo must be one we can explain. (log 6)

## Done means
- it builds and you ran it
- tests pass
- you listed every file you changed and why, and flagged anything not in SPEC.md

## When unsure
Ask. Do not guess.
