# Review log

Things the agent got wrong, how we noticed, and how we fixed them.
Format from lecture 1, slide 33. Written by us.

## 1 · Incomplete Hebrew translation
Generated:  values-iw/strings.xml without cell_description and cell_empty
Why wrong:  TalkBack reads cells in English inside a Hebrew UI, and lint fails with MissingTranslation
Found by:   lintDebug output and comparing values/ with values-iw/ during PR #2 review
Fix:        Added both strings to values-iw/strings.xml with matching format args (%1$d, %2$d, %3$s)
Rule:       Every string in values/strings.xml also exists in values-iw/strings.xml

## 2 · Duplicated layout in PreviewGame
Generated:  A private PreviewGame composable that copied GameScreen's Column layout
Why wrong:  Previews can drift and show a different layout than the real screen
Found by:   PR #2 review — the same Column code appeared twice in GameScreen.kt
Fix:        Extracted stateless GameContent; both GameScreen and previews call it
Rule:       GameContent is stateless; previews call GameContent, never a copy

## 3 · Fixed 96.dp cells
Generated:  Every cell used size(96.dp), creating a fixed 288dp board that ignores screen size
Why wrong:  In landscape and at 200% font scale, Play again can be cut off
Found by:   PR #2 review of the board layout and responsiveness
Fix:        Board uses widthIn(max = 360.dp) + aspectRatio(1f), cells use weight(1f), and the column scrolls when needed
Rule:       No fixed cell sizes; the board must fit landscape, 320dp and font 200%

## 4 · No tests for the edge cases of the rules
Generated:  GameStateTest covered a win in a row, a column and both diagonals, and a draw. It had no game where the 9th move fills the board and wins, and no test for a cell index outside 0..8.
Why wrong:  When the 9th move wins, the board is full and there is a winner. If the draw check ran first, the game would show "Draw" instead of "X wins", and no test would catch it. The require on the index was never tested either.
Found by:   Code review of main before the UI, question "what happens when the last move wins?"
Fix:        Added the tests winOnTheLastMove_isAWin_notADraw and play_outsideTheBoard_throws.
Rule:       Tests cover the edge cases of every rule: the last possible move and input outside the allowed range.

## 5 · GameState accepted a board of any size
Generated:  data class GameState(val board: List<Player?>) did not check the board size, so GameState(List(8) { null }) was created without an error.
Why wrong:  The crash came only later, as an IndexOutOfBoundsException inside result, far from the real bug.
Found by:   Code review of main, question "what can a caller pass to the constructor?"
Fix:        Added init { require(board.size == 9) } to GameState, and the test board_mustHaveNineCells.
Rule:       A model checks its own invariants in init with require, and a test covers each check.

## 6 · Template example tests left in the project
Generated:  The agent added GameStateTest next to the template's ExampleUnitTest (checks that 2 + 2 is 4) and ExampleInstrumentedTest (checks the package name) and did not delete them.
Why wrong:  They test nothing in our app, yet they count toward "tests pass" and make the test report look bigger than it is.
Found by:   Code review of main, going through the file list one file at a time.
Fix:        Deleted both files. The real tests are in GameStateTest.
Rule:       Delete template leftovers (example tests, sample code) once the real code exists; every file in the repo must be one we can explain.
