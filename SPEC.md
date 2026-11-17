# Tic Tac Toe (A1)

Goal: two people play Tic Tac Toe against each other on one Android device.
Users: two players sharing one phone.

## Must have
1. A 3x3 board. Tapping an empty cell places the current player's mark.
2. X always moves first, then O, alternating.
3. The screen always shows whose turn it is.
4. Tapping a taken cell, or any cell after the game ended, does nothing.
5. The game detects a win (3 in a row, column or diagonal) and a draw (board full, no winner).
6. When the game ends, it shows the result: "X wins", "O wins" or "Draw", and a **Play again** button.
7. Play again clears the board and X moves first.
8. Rotating the phone mid-game keeps the board, the turn and the result.

## Out of scope
Playing against the computer, score across games, online play, sound, settings.

## Tech
Kotlin, Jetpack Compose and Material 3 only. No XML layouts.

## Done when
- `./gradlew assembleDebug` passes on a clean clone.
- Every must-have above was checked by hand on the emulator, including rotation.
- Unit tests for the win and draw logic pass (`./gradlew test`).
- Both partners can explain every line without the agent.
