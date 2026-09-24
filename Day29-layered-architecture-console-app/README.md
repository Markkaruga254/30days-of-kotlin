# Day 29: Putting It Together: A Console App With Architecture

## 📖 Topic to read today
StateFlow section of the Flow docs — the exact pattern this day implements
https://kotlinlang.org/docs/flow.html#state-flow

## 🎯 End-of-day assignment
Build a console app: a `TaskRepository` (suspend functions, in-memory), a `TaskController`
(holds a `StateFlow<List<Task>>`, exposes `addTask`, `toggleDone`), and a `main` that "renders" state
changes by collecting the flow and printing.

**Deliverable:** `Day29.kt` with the full Repository + Controller + StateFlow chain wired up and
demonstrated with at least 2 state updates.

**Note:** This file is, structurally, an Android `ViewModel` + `Repository` with the UI layer stripped
out. When you open Android Studio, you should recognize this shape immediately.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day29.kt`.
- Committed to git with a message like `Day 29: Putting It Together: A Console App With Architecture`.
