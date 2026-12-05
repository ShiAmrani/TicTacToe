# Review log

Things the agent got wrong, how we noticed, and how we fixed them.
Format from lecture 1, slide 33. Written by us; the agent only formats.

<!--
## 1 · Short title
Generated:  what the agent wrote
Why wrong:  why it is wrong
Found by:   how we noticed (review question, checklist item, test, running the app)
Fix:        what we changed
Rule:       the line added to CLAUDE.md so it does not happen again
-->

## 1 · No test for the edge cases of the rules
Generated:  GameStateTest with wins in a row, a column and both diagonals, and a draw, but no game where the 9th move fills the board and wins, and no test for a cell index outside 0..8.
Why wrong:  "Full board" and "someone won" are both true after a winning 9th move. If the draw check ran first, the game would show "Draw" instead of "X wins", and no test would catch it. The require on the index was never checked either.
Found by:   Code review of main before the UI starts, review question "what happens when the last move wins?"
Fix:        Added winOnTheLastMove_isAWin_notADraw and play_outsideTheBoard_throws.
Rule:       Tests cover the edge cases of every rule: the last possible move and input outside the allowed range.
