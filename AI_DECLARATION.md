# AI declaration (A1 Tic Tac Toe)

Course 681180, Mobile Application Development, Colman College.
Pair: Shira Amrani (ShiAmrani) and Eliran (EliranS1009).

We used an AI coding agent in this assignment, as the course allows and expects.
We read, ran and checked everything we submit, and each of us can explain every line without the agent.
This file is our declaration in the repo. We also fill in the course AI declaration form.

## Tools
| Who | Tool | Model |
| --- | --- | --- |
| Shira | Claude Code (Claude desktop app) | Claude Opus 5.5 |
| Eliran | Claude Code (VS Code extension) | _Eliran: fill in_ |

## What the agent did, and what we did

### Shira: game logic and tests
- **Planning.** The agent helped turn the brief (`docs/a1-brief.md`) into `SPEC.md` and wrote the first draft of `CLAUDE.md`. I chose the scope and the rules and approved both files before any code.
- **Code.** The agent wrote `game/GameState.kt` and `GameStateTest.kt` step by step, tests first: a commit with failing tests, then the moves and turns, then win, draw and reset. I reviewed each step and asked for changes before committing.
- **Review.** I asked the agent to review the code on `main` the way a lecturer would. It found 3 real problems (REVIEW_LOG entries 1-3). The agent wrote the fixes and the entries in the five-field format; I read and approved each one before it was committed.
- **Also.** The agent helped set up Android Studio, the emulator and GitHub, and summarized the lecture notes and the brief for me.

### Eliran: Compose UI
_Eliran: fill in what the agent did in your part (the screen, the save string and its tests, previews, Hebrew strings) and what you did yourself._

## How we checked the agent's work
- **Tests.** `./gradlew test` passes. We wrote the tests before the code and checked they fail without it. For the logic we also broke the code on purpose (removed a diagonal, allowed a move after the end, let O start) and saw the tests fail.
- **Build and lint.** `./gradlew assembleDebug` passes on a clean clone, and `./gradlew lintDebug` has no errors.
- **Review.** The logic and the UI each went through Pull Requests that the other partner reviewed before merging.
- **Running the app.** We checked every must-have in `SPEC.md` on the emulator, including rotation, dark mode and Hebrew.
- **REVIEW_LOG.md.** Every mistake of the agent that we caught is logged there, with the rule we added to `CLAUDE.md` so it does not happen again.

## Git and GitHub
- In Shira's part, the agent ran the git commands (commits, pushes, opening Pull Requests, posting my review comments) after I asked it to. Commits are under our own names.
- Approving and merging a Pull Request was always done by the partner who reviewed it.
- No secrets or keys were given to the agent or put in the repo.
