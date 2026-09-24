# Day 28: File I/O & Serialization Basics

## 📖 Topic to read today
Serialization guide (skim for the shape; full setup needs a Gradle dependency)
https://kotlinlang.org/docs/serialization.html

## 🎯 End-of-day assignment
Write a list of `Task` objects to a CSV-style text file, then read it back and reconstruct
the objects.

**Deliverable:** `Day28.kt` writing to `tasks.csv` and reading it back into a matching `List<Task>`.

**Stretch:** Add `kotlinx-serialization-json` to a Gradle project and rewrite this using real
`@Serializable` data classes with `Json.encodeToString` / `decodeFromString`.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day28.kt`.
- Committed to git with a message like `Day 28: File I/O & Serialization Basics`.
