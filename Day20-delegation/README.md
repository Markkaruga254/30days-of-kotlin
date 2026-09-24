# Day 20: Delegation: by, lazy, observable

## 📖 Topic to read today
Delegation; Delegated properties (lazy, observable)
https://kotlinlang.org/docs/delegated-properties.html

## 🎯 End-of-day assignment
Use `by lazy` for an expensive computed property. Use `Delegates.observable` to log
changes to a variable. Implement class delegation:
`class SmartList(list: MutableList<Int>) : MutableList<Int> by list` overriding `add` to log.

**Deliverable:** `Day20.kt` proving `by lazy` only computes once, `observable` logs a change, and `SmartList.add` logs.

**Stretch:** Write your own custom delegate class implementing `getValue`/`setValue` — the low-level
mechanism `by lazy` and `by Delegates.observable` are built on.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day20.kt`.
- Committed to git with a message like `Day 20: Delegation: by, lazy, observable`.
