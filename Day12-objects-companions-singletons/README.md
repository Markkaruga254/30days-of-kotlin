# Day 12: Object Declarations, Companion Objects, Singletons

## 📖 Topic to read today
Object expressions and declarations; companion objects
https://kotlinlang.org/docs/object-declarations.html

## 🎯 End-of-day assignment
Build a `Logger` singleton with `log(message: String)` that prefixes timestamps. Build a
`User` class with a `companion object` factory `fun fromCsv(line: String): User`.

**Deliverable:** `Day12.kt` with `Logger` and `User.fromCsv` both exercised.

**Stretch:** Make `Logger` print the current thread name too (`Thread.currentThread().name`) — small
preview of why this matters once coroutines show up in Week 4.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day12.kt`.
- Committed to git with a message like `Day 12: Object Declarations, Companion Objects, Singletons`.
