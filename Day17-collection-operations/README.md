# Day 17: Collection Operations: map/filter/reduce/fold/groupBy

## 📖 Topic to read today
Collection operations overview — map, filter, fold, groupBy, and friends
https://kotlinlang.org/docs/collection-operations.html

## 🎯 End-of-day assignment
Given a `List<Employee>` (name, department, salary), compute: employees earning > 50000
(`filter`), total payroll (`sumOf`), payroll grouped by department (`groupBy` + `mapValues`), and the
highest-paid employee (`maxByOrNull`).

**Deliverable:** `Day17.kt` with all four computations printed.

**Stretch:** Rewrite `totalPayroll` using `fold(0.0) { acc, emp -> acc + emp.salary }` instead of `sumOf`,
and comment on why `fold` is more general.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day17.kt`.
- Committed to git with a message like `Day 17: Collection Operations: map/filter/reduce/fold/groupBy`.
