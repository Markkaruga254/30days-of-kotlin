fun assertEqual(actual: Any?, expected: Any?, testName: String) {
    if (actual != expected) throw AssertionError("$testName FAILED: expected $expected, got $actual")
    println("$testName PASSED")
}

fun test_safeDivide_success() {
    val result = safeDivide(10, 2)
    assertEqual(result.getOrNull(), 5, "test_safeDivide_success")
}

fun test_safeDivide_by_zero() {
    val result = safeDivide(10, 0)
    assertEqual(result.isFailure, true, "test_safeDivide_by_zero")
}

fun main() {
    test_safeDivide_success()
    test_safeDivide_by_zero()
}

// Reuses safeDivide() from Day 19 — copy that function in here (or import it if your
// project is structured as a proper multi-file Gradle module by this point).
