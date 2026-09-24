# Day 05: Collections I: List, Set, Map Basics

## 📖 Topic to read today
Collections overview — List, Set, Map, mutable vs read-only
https://kotlinlang.org/docs/collections-overview.html

## 🎯 End-of-day assignment
Build a `mutableListOf<String>()` of 5 tasks. Add one, remove one, check `contains`, iterate with
index using `withIndex()`. Build a `Map<String, Int>` of task -> priority and print it sorted by priority.

**Deliverable:** `Day05.kt` demonstrating add/remove/contains/withIndex, plus the sorted map print.

**Stretch:** Rewrite the map sort using `sortedBy { it.value }` on `.entries` instead of converting to a list of pairs.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day05.kt`.
- Committed to git with a message like `Day 05: Collections I: List, Set, Map Basics`.
