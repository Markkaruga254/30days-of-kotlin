# 30 Days of Kotlin — Hardcore Mastery Challenge

A 30-day, no-mercy path from zero to "ready for Android Studio." Every day is its own folder:
a `README.md` with the topic to read and the end-of-day assignment, and a `solution/` folder
with a reference implementation. **Do not open `solution/` until you've written and run your own.**

Rules of engagement:
- One `.kt` file per day, written by you, before touching `solution/`.
- Commit daily. The commit history is part of the proof-of-work.
- If a day takes under 20 minutes, you're not pushing hard enough — do the Stretch goal too.

## Index

### Week 1 — Core Language Mechanics

- [Day 01: Variables, Types & String Templates](./Day01-variables-types-strings/README.md)
- [Day 02: Control Flow: if/when as Expressions](./Day02-control-flow-if-when/README.md)
- [Day 03: Functions, Default & Named Arguments](./Day03-functions-defaults-named-args/README.md)
- [Day 04: Null Safety](./Day04-null-safety/README.md)
- [Day 05: Collections I: List, Set, Map Basics](./Day05-collections-basics/README.md)
- [Day 06: Loops, Ranges, and repeat](./Day06-loops-ranges/README.md)
- [Day 07: Week 1 Capstone — CLI Expense Tracker (v1)](./Day07-week1-capstone-expense-tracker/README.md)

### Week 2 — Object-Oriented Kotlin

- [Day 08: Classes & Constructors](./Day08-classes-constructors/README.md)
- [Day 09: Inheritance & Interfaces](./Day09-inheritance-interfaces/README.md)
- [Day 10: Data Classes, Equality, copy()](./Day10-data-classes-equality/README.md)
- [Day 11: Sealed Classes & Enums](./Day11-sealed-classes-enums/README.md)
- [Day 12: Object Declarations, Companion Objects, Singletons](./Day12-objects-companions-singletons/README.md)
- [Day 13: Generics](./Day13-generics/README.md)
- [Day 14: Week 2 Capstone — Library Management System](./Day14-week2-capstone-library-system/README.md)

### Week 3 — Functional Kotlin

- [Day 15: Lambdas & Higher-Order Functions](./Day15-lambdas-higher-order-functions/README.md)
- [Day 16: Extension Functions & Properties](./Day16-extension-functions-properties/README.md)
- [Day 17: Collection Operations: map/filter/reduce/fold/groupBy](./Day17-collection-operations/README.md)
- [Day 18: Scope Functions: let, run, with, apply, also](./Day18-scope-functions/README.md)
- [Day 19: Exception Handling & Custom Exceptions](./Day19-exceptions-result/README.md)
- [Day 20: Delegation: by, lazy, observable](./Day20-delegation/README.md)
- [Day 21: Week 3 Capstone — Mini Functional Task Manager](./Day21-week3-capstone-task-manager/README.md)

### Week 4 — Coroutines, Real Patterns, and Android Prep

- [Day 22: Coroutines Basics: launch, suspend, delay](./Day22-coroutines-basics/README.md)
- [Day 23: Coroutine Scopes, Dispatchers, and Cancellation](./Day23-coroutine-scopes-dispatchers/README.md)
- [Day 24: Flow Basics](./Day24-flow-basics/README.md)
- [Day 25: Building a Small Repository Pattern (No Android Yet)](./Day25-repository-pattern/README.md)
- [Day 26: Testing Your Kotlin Code](./Day26-testing-your-code/README.md)
- [Day 27: DSL-Style Builders (Preview of Jetpack Compose Thinking)](./Day27-dsl-builders/README.md)
- [Day 28: File I/O & Serialization Basics](./Day28-file-io-serialization/README.md)
- [Day 29: Putting It Together: A Console App With Architecture](./Day29-layered-architecture-console-app/README.md)
- [Day 30: Capstone: Full CLI Application + GitHub Publish](./Day30-capstone-finance-tracker-publish/README.md)

## After Day 30: What "Ready for Android Studio" Actually Means

You are ready when, without looking anything up, you can:
- Explain the difference between `val`/`var`, structural vs referential equality, and null safety operators.
- Write a sealed class hierarchy to model UI state.
- Write a `suspend fun`, know when to use `launch` vs `async`, and explain `StateFlow` vs plain `Flow`.
- Design a Repository interface with at least one real and one fake implementation.
- Read someone else's Kotlin and immediately recognize `apply`/`let`/`also`/`run`/`with` usage and why each was chosen.

If any of those feel shaky, repeat that week before opening Android Studio — the IDE and XML/Compose
layer are the easy part; this language fluency is the actual foundation.
