# Day 13: Generics

## 📖 Topic to read today
Generics — generic classes/functions, bounded type parameters
https://kotlinlang.org/docs/generics.html

## 🎯 End-of-day assignment
Write a generic `class Box<T>(var content: T)`. Write `fun <T : Comparable<T>> maxOf(a: T, b: T): T`.
Write a generic `Stack<T>` with `push`, `pop`, `peek`, `isEmpty`.

**Deliverable:** `Day13.kt` with `Box`, `maxOf` (tested on both Int and String), and a working `Stack<String>`.

**Stretch:** Constrain `Stack<T>` to `T : Any` (no nulls allowed) and confirm it fails to compile otherwise.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day13.kt`.
- Committed to git with a message like `Day 13: Generics`.
