# Day 23: Coroutine Scopes, Dispatchers, and Cancellation

## 📖 Topic to read today
Coroutine context and dispatchers
https://kotlinlang.org/docs/coroutine-context-and-dispatchers.html

## 🎯 End-of-day assignment
Simulate a long-running download using a coroutine on `Dispatchers.Default`. Cancel it
after 500ms using `job.cancel()` and prove the coroutine stops (check `isActive` inside the loop).

**Deliverable:** `Day23.kt` showing progress logs stopping around 50% after cancellation.

**Stretch:** Wrap the loop body in `try/finally`, printing "Cleanup done" in `finally` — this is exactly
the pattern Android ViewModels rely on for cancellation cleanup.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day23.kt`.
- Committed to git with a message like `Day 23: Coroutine Scopes, Dispatchers, and Cancellation`.
