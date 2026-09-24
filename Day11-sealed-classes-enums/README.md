# Day 11: Sealed Classes & Enums

## 📖 Topic to read today
Sealed classes and interfaces; Enum classes
https://kotlinlang.org/docs/sealed-classes.html

## 🎯 End-of-day assignment
Model `enum class OrderStatus { PENDING, SHIPPED, DELIVERED, CANCELLED }`. Model a
`sealed class NetworkResult` with `Success(data: String)`, `Error(message: String)`, `Loading`, and a
function that handles all cases with an **exhaustive** `when` (no `else`).

**Deliverable:** `Day11.kt` with the enum, the sealed class, and the exhaustive `when` handler tested
against all 3 cases.

**Stretch:** Add `Empty` as a 4th `NetworkResult` subtype and update the `when` — notice the compiler
forces you to handle it. That enforcement is the entire point of sealed classes.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day11.kt`.
- Committed to git with a message like `Day 11: Sealed Classes & Enums`.
