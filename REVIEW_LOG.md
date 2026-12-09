# Review log

Things the agent got wrong, how we noticed, and how we fixed them.
Format from lecture 1, slide 33. Every entry is a real mistake from this repo's history.

## 1 · Out-of-scope Hebrew translation
Generated:  app/src/main/res/values-iw/strings.xml, a Hebrew copy of the strings,
            added "to match lecture 4" and committed with the board grid
Why wrong:  not in SPEC.md (rule: nothing outside the spec). It was also incomplete:
            cell_description and cell_empty were missing, so TalkBack mixed languages
Found by:   reviewing the diff of commit 1 against SPEC.md and CLAUDE.md "Never"
Fix:        removed values-iw; all strings stay in res/values/strings.xml
Rule:       CLAUDE.md, Never: new languages or resource folders that SPEC.md does not list

<!--
## 1 · Short title
Generated:  what the agent wrote
Why wrong:  why it is wrong
Found by:   how we noticed (review question, checklist item, test, running the app)
Fix:        what we changed
Rule:       the line added to CLAUDE.md so it does not happen again
-->
