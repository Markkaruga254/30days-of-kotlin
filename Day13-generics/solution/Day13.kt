class Box<T>(var content: T) {
    fun get(): T = content
    fun set(value: T) { content = value }
}

fun <T : Comparable<T>> maxOf(a: T, b: T): T = if (a > b) a else b

class Stack<T> {
    private val items = mutableListOf<T>()
    fun push(item: T) = items.add(item)
    fun pop(): T? = if (items.isEmpty()) null else items.removeAt(items.size - 1)
    fun peek(): T? = items.lastOrNull()
    fun isEmpty() = items.isEmpty()
}

fun main() {
    val box = Box(42)
    println(box.get())
    println(maxOf(3, 7))
    println(maxOf("apple", "banana"))

    val stack = Stack<String>()
    stack.push("a"); stack.push("b"); stack.push("c")
    println(stack.pop())
    println(stack.peek())
}
