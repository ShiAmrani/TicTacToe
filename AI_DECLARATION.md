# AI declaration (A1 Tic Tac Toe)

Course 681180, Mobile Application Development, Colman College.
Pair: Shira Amrani (ShiAmrani) and Eliran (EliranS1009).

We used an AI coding agent in this assignment, as the course allows and expects.
We checked what it produced, and each of us can explain every line without the agent.

## Tools
| Who | Tool | Model |
| --- | --- | --- |
| Shira | Claude Code (Claude desktop app) | Claude Opus 5.5 and 5.6 |
| Eliran | GitHub Copilot in VS Code, agent mode | _Eliran: fill in_ |

## What the agent did, and what we did

### Shira: planning, game logic and tests
- **Planning.** The agent helped turn the brief (`docs/a1-brief.md`) into `SPEC.md` and wrote the first draft of `CLAUDE.md`. I chose the scope and the rules and approved both files before any code.
- **Game logic.** The agent wrote `game/GameState.kt` and `GameStateTest.kt` step by step, tests first: failing tests, then moves and turns, then win, draw and reset. I reviewed each step before it was committed.
- **Review of the logic.** I checked the code on `main` before the UI started, reported the bugs (REVIEW_LOG entries 4-6) and asked the agent to check too. The agent confirmed them. Then we fixed and documented them: the agent wrote the fixes and a first draft of the entries, and I rewrote the entries in my own words.
- **Review of the UI (PR 2).** The agent reviewed Eliran's code against the brief and SPEC and wrote the review comments. I approved them, and the agent posted them, including the final approval, from my GitHub account.
- **Fixes in the UI.** The agent found and fixed two bugs: in landscape the turn was hidden while playing the bottom row, and two very fast taps lost a move. It also made `textToGame` reject unknown letters and removed template leftovers.
- **Setup.** The agent helped install the Android SDK and the emulator, and set up GitHub.

### Eliran: Compose UI
_Eliran: fill in what the agent did in your part (the screen, saving the board as text and its tests, previews, Hebrew strings, REVIEW_LOG entries 1-3) and what you did yourself._

## How we checked the agent's work
- **Tests.** `./gradlew test` passes (16 unit tests). For the logic we wrote the tests before the code and saw them fail first.
- **Every possible game.** The agent ran a temporary test that played all 255,168 possible games and checked the result, the turn and saving the board in each one. It is not in the repo.
- **Build and lint.** `./gradlew assembleDebug` passes on a clean clone, and `./gradlew lintDebug` has no errors.
- **Running the app.** The agent ran every must-have in `SPEC.md` on emulators with Android 16 and Android 7, including rotation, and checked Hebrew, dark mode, font 200%, a small phone and a tablet on Android 16. Shira also played the game herself and checked a win, a draw, Play again, rotation in the middle of a game and a tap on a taken cell. _Eliran: add what you checked yourself._
- **Review.** Each Pull Request was reviewed by the other partner before merging.
- **REVIEW_LOG.md.** Every mistake of the agent that we caught is logged there, with the rule we added to `CLAUDE.md` so it does not happen again.

## Git and GitHub
- In Shira's part, the agent ran the git and GitHub commands (commits, pushes, Pull Requests, review comments and approvals) after Shira asked it to. Commits are under our own names; commits the agent made end with a `Co-Authored-By: Claude` line.
- No secrets or keys were given to the agent or put in the repo.
