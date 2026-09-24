# Day 09: Inheritance & Interfaces

## 📖 Topic to read today
Inheritance, and Interfaces (default methods, abstract classes)
https://kotlinlang.org/docs/inheritance.html

## 🎯 End-of-day assignment
Design `interface Payable { fun pay(amount: Double): String }`. Create `MpesaPayment` and
`CardPayment` implementing it differently. Add `abstract class Employee(val name: String)` with
`abstract fun payDay(): String`, then a `Contractor` subclass using a `Payable`.

**Deliverable:** `Day09.kt` with at least 2 `Payable` implementations and 1 `Employee` subclass, run against 2+ employees.

**Stretch:** Add a `PayrollProcessor` class that takes `List<Employee>` and prints all payday messages.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day09.kt`.
- Committed to git with a message like `Day 09: Inheritance & Interfaces`.
