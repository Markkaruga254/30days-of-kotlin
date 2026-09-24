# Day 10: Data Classes, Equality, copy()

## 📖 Topic to read today
Data classes — equals/hashCode/toString/copy, destructuring
https://kotlinlang.org/docs/data-classes.html

## 🎯 End-of-day assignment
Model `data class Product(val id: Int, val name: String, val price: Double)`. Show two products
with equal values are `==` but not `===`. Use `copy()` to create a discounted version. Destructure a
product into `(id, name, price)`.

**Deliverable:** `Day10.kt` demonstrating `==` vs `===`, `copy()`, and destructuring.

**Stretch:** Write `fun applyDiscount(products: List<Product>, percent: Double): List<Product>` using `map` + `copy`.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day10.kt`.
- Committed to git with a message like `Day 10: Data Classes, Equality, copy()`.
