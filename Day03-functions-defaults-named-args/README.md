# Day 03: Functions, Default & Named Arguments

## 📖 Topic to read today
Functions — declarations, default arguments, named arguments, single-expression functions
https://kotlinlang.org/docs/functions.html

## 🎯 End-of-day assignment
Write `fun buildInvoice(item: String, price: Double, quantity: Int = 1, taxRate: Double = 0.16): Double`
that returns total cost. Call it multiple times mixing named and positional arguments.

**Deliverable:** `Day03.kt` calling `buildInvoice` at least 3 different ways (defaults only, named args, all args).

**Stretch:** Turn it into a vararg function `buildInvoice(vararg items: Pair<String, Double>)` that sums a whole cart.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day03.kt`.
- Committed to git with a message like `Day 03: Functions, Default & Named Arguments`.
