class BankAccount(val owner: String, balance: Double) {
    var balance: Double = balance
        private set

    constructor(owner: String) : this(owner, 0.0)

    init {
        require(balance >= 0) { "Balance cannot start negative" }
    }

    fun deposit(amount: Double) {
        require(amount > 0) { "Deposit must be positive" }
        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount in 0.0..balance) { "Invalid withdrawal amount" }
        balance -= amount
    }
}

fun main() {
    val acc = BankAccount("Mark")
    acc.deposit(1000.0)
    acc.withdraw(300.0)
    println("${acc.owner}'s balance: ${acc.balance}")
}
