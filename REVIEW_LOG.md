# Review log

Things the agent got wrong, how we noticed, and how we fixed them.
Format from lecture 1, slide 33. Written by us; the agent only formats.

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