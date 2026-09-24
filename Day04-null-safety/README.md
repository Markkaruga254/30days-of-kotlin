# Day 04: Null Safety

## 📖 Topic to read today
Null safety — ?, ?:, !!, ?., safe casts (as?)
https://kotlinlang.org/docs/null-safety.html

## 🎯 End-of-day assignment
Write `fun parseAge(input: String): Int?` that safely parses a string to an Int (returns null on
failure, no exceptions). Write a caller that uses `?:` to default to 0, and one that uses `?.let` to print
only when non-null.

**Deliverable:** `Day04.kt` tested against at least 4 inputs including an empty string and a non-numeric string.

**Rule:** Do not use `!!` anywhere in this file. If tempted, redesign the function signature instead —
that instinct is the actual lesson.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day04.kt`.
- Committed to git with a message like `Day 04: Null Safety`.
