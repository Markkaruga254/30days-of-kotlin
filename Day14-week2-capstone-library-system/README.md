# Day 14: Week 2 Capstone — Library Management System

## 📖 Topic to read today
Re-skim Days 8–13 — synthesis day, no new docs
https://kotlinlang.org/docs/classes.html

## 🎯 End-of-day assignment
Build a small library system: `abstract class LibraryItem(val title: String)`, subclasses `Book`
and `Magazine`. A `sealed class BorrowResult` (`Success`, `AlreadyBorrowed`, `NotFound`). A `Library` class
managing items and a borrow/return system.

**Deliverable:** `Day14.kt` with the full hierarchy and a `main` that borrows the same item twice, borrows
an unknown item, and prints the correct `BorrowResult` for each via exhaustive `when`.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day14.kt`.
- Committed to git with a message like `Day 14: Week 2 Capstone — Library Management System`.
