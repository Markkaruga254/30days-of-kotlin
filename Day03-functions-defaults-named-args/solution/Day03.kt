fun buildInvoice(item: String, price: Double, quantity: Int = 1, taxRate: Double = 0.16): Double {
    val subtotal = price * quantity
    return subtotal + (subtotal * taxRate)
}

fun main() {
    println(buildInvoice("Laptop", 80000.0))
    println(buildInvoice("Mouse", 1200.0, quantity = 3))
    println(buildInvoice(item = "Router", price = 5000.0, taxRate = 0.0))
}
