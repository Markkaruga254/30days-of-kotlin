fun gradeFor(score: Int): String = when {
    score >= 90 -> "A"
    score >= 80 -> "B"
    score >= 70 -> "C"
    score >= 60 -> "D"
    else -> "F"
}

fun main() {
    listOf(95, 82, 71, 40).forEach { println("$it -> ${gradeFor(it)}") }
}
