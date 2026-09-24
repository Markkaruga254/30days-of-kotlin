# Day 24: Flow Basics

## 📖 Topic to read today
Asynchronous Flow — flow builder, collect, operators, StateFlow
https://kotlinlang.org/docs/flow.html

## 🎯 End-of-day assignment
Write `fun numberStream(): Flow<Int>` emitting 1..5 with a delay between each. Collect it,
then transform it with `.map { it * it }.filter { it % 2 == 0 }` and collect again.

**Deliverable:** `Day24.kt` with both collections printed.

**Stretch:** Model a counter with `MutableStateFlow(0)` and an `increment()` function, then collect and
print on change — this is the pattern behind Android `ViewModel` state.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day24.kt`.
- Committed to git with a message like `Day 24: Flow Basics`.
