# Day 22: Coroutines Basics: launch, suspend, delay

## 📖 Topic to read today
Coroutines basics — suspend functions, runBlocking, launch, async/await
https://kotlinlang.org/docs/coroutines-basics.html

## 🎯 End-of-day assignment
Write two `suspend fun` functions simulating network calls with `delay()`. Run them
sequentially, then concurrently with `async`, and observe the time difference with `measureTimeMillis`.

**Deliverable:** `Day22.kt` printing both the sequential and concurrent timings. Needs the
`kotlinx-coroutines-core` dependency (built into Kotlin Playground's coroutines template, or add it via Gradle).

**Stretch:** Add a third concurrent call and confirm total time stays near 1000ms, not 3000ms.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day22.kt`.
- Committed to git with a message like `Day 22: Coroutines Basics: launch, suspend, delay`.
