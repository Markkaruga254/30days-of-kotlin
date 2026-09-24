# Day 19: Exception Handling & Custom Exceptions

## 📖 Topic to read today
Exceptions; and the kotlin.Result API
https://kotlinlang.org/docs/exceptions.html

## 🎯 End-of-day assignment
Write a custom `class InvalidTransactionException(message: String) : Exception(message)`.
Write `fun safeDivide(a: Int, b: Int): Result<Int>` using Kotlin's `Result` type (no exceptions escaping).
Handle both outcomes with `onSuccess`/`onFailure`.

**Deliverable:** `Day19.kt` calling `safeDivide` with a valid and a zero-denominator input.

**Stretch:** Wrap a risky operation (parsing user input to Int, then dividing) in `runCatching { }` and chain `.map { }` on the `Result`.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day19.kt`.
- Committed to git with a message like `Day 19: Exception Handling & Custom Exceptions`.
