fun parseAge(input: String): Int? = input.toIntOrNull()

fun main() {
    val inputs = listOf("25", "abc", "-3", "")
    for (raw in inputs) {
        val age = parseAge(raw) ?: 0
        println("Input: '$raw' -> age=$age")
        parseAge(raw)?.let { println("  valid age found: $it") }
    }
}
