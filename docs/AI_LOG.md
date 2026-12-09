# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-08 | @Tigger-TH | Claude Opus 5.5 (Claude Code) | แบบร่าง storyboard แบบตัวอักษร `docs/ai/l3-storyboard-check-out.md`, `docs/ai/l3-storyboard-check-in.md` | เทียบกับ story #2, #3 บน board และ intent ของทีม ใช้รหัสผู้ยืมสมมติ | Kept เป็นแบบร่าง ภาพจริงวาดมือ |
| 2026-12-09 | @kamol-deeyeangyang and @Tigger-TH | none (instructor sample draft); Claude Opus 5.5 (Claude Code) for the fix | findByRating draft and 2 tests (instructor); 4 tests from the Javadoc, method body and docs/A1.md (Claude) | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green (24 tests) | Rejected the sort, the mutable list, the null-returns-all branch and its test; kept 1 draft test and the @see suggestion |
