fun operateOnList(list: List<Int>, operation: (Int) -> Int): List<Int> = list.map(operation)

fun main() {
    val numbers = listOf(1, 2, 3, 4, 5)
    println(operateOnList(numbers) { it * 2 })
    println(operateOnList(numbers) { it * it })
    println(operateOnList(numbers) { -it })
}
