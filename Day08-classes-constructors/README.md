# Day 08: Classes & Constructors

## 📖 Topic to read today
Classes — primary/secondary constructors, init blocks, custom getters/setters
https://kotlinlang.org/docs/classes.html

## 🎯 End-of-day assignment
Model a `BankAccount` class with `owner: String`, `balance: Double` (private setter), a secondary
constructor that starts balance at 0, and `deposit()`/`withdraw()` methods that validate amounts.

**Deliverable:** `Day08.kt` with `BankAccount`, exercised with a deposit and a withdrawal, printing the final balance.

**Stretch:** Make `withdraw` throw a custom `InsufficientFundsException` instead of a generic exception.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day08.kt`.
- Committed to git with a message like `Day 08: Classes & Constructors`.
