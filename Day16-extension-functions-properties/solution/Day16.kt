fun String.isValidEmail(): Boolean = Regex("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$").matches(this)
fun Int.isEven(): Boolean = this % 2 == 0
val List<Int>.average2: Double
    get() = if (isEmpty()) 0.0 else sum().toDouble() / size

fun main() {
    println("mkmark938@gmail.com".isValidEmail())
    println("not-an-email".isValidEmail())
    println(7.isEven())
    println(listOf(1, 2, 3, 4).average2)
}
