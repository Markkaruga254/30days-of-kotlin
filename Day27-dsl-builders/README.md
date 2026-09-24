# Day 27: DSL-Style Builders (Preview of Jetpack Compose Thinking)

## 📖 Topic to read today
Type-safe builders — the DSL pattern behind Compose's mental model
https://kotlinlang.org/docs/type-safe-builders.html

## 🎯 End-of-day assignment
Build a tiny HTML-ish DSL: `fun html(block: HtmlBuilder.() -> Unit): String` that lets you
write nested tags using a trailing lambda and produces a string. Even a 2-level DSL
(`html { body { p("hello") } }`) is enough.

**Deliverable:** `Day27.kt` producing valid nested "HTML" output from the DSL.

**Stretch:** Add `h1(text: String)` to `BodyBuilder` and use it — notice how naturally the DSL scales.
This *is* the mental model behind `@Composable` functions.

## ✅ Definition of done
- Code compiles and runs.
- You wrote it yourself before opening `solution/Day27.kt`.
- Committed to git with a message like `Day 27: DSL-Style Builders (Preview of Jetpack Compose Thinking)`.
