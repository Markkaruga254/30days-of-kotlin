data class Product(val id: Int, val name: String, val price: Double)

fun main() {
    val p1 = Product(1, "Keyboard", 3500.0)
    val p2 = Product(1, "Keyboard", 3500.0)
    println(p1 == p2)   // true (structural equality)
    println(p1 === p2)  // false (different instances)

    val discounted = p1.copy(price = p1.price * 0.9)
    println(discounted)

    val (id, name, price) = p1
    println("$id | $name | $price")
}
