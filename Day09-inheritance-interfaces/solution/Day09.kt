interface Payable {
    fun pay(amount: Double): String
}

class MpesaPayment(private val phone: String) : Payable {
    override fun pay(amount: Double) = "Sent KES $amount to M-Pesa $phone"
}

class CardPayment(private val last4: String) : Payable {
    override fun pay(amount: Double) = "Charged KES $amount to card ending $last4"
}

abstract class Employee(val name: String) {
    abstract fun payDay(): String
}

class Contractor(name: String, private val method: Payable, private val rate: Double) : Employee(name) {
    override fun payDay() = method.pay(rate)
}

fun main() {
    val c1 = Contractor("Mark", MpesaPayment("0712345678"), 15000.0)
    val c2 = Contractor("Ali", CardPayment("4242"), 20000.0)
    println(c1.payDay())
    println(c2.payDay())
}
