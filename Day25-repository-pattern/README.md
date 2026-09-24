# Day 25: Building a Small Repository Pattern (No Android Yet)

## 📖 Topic to read today
kotlin.Result API reference (used here for the repository return type)
https://kotlinlang.org/api/latest/jvm/stdlib/kotlin/-result/

## 🎯 End-of-day assignment
Design `interface UserRepository { suspend fun getUser(id: Int): Result<User> }` with two
implementations: `RemoteUserRepository` (simulated delay + failure case) and `FakeUserRepository`
(instant/deterministic, for testing).

**Deliverable:** `Day25.kt` calling both implementations, handling success and failure via `onSuccess`/`onFailure`.

**Stretch:** Add an in-memory cache (`MutableMap<Int, User>`) to `RemoteUserRepository` so a repeated
call for the same `id` skips the delay.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day25.kt`.
- Committed to git with a message like `Day 25: Building a Small Repository Pattern (No Android Yet)`.
