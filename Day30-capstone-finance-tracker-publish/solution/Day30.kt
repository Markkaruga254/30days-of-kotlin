import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import java.io.File

data class Transaction(val id: Int, val amount: Double, val category: String, val isIncome: Boolean)

class FinanceRepository(private val path: String) {
    private val transactions = mutableListOf<Transaction>()
    private var nextId = 1

    init { if (File(path).exists()) load() }

    fun add(amount: Double, category: String, isIncome: Boolean): Transaction {
        val t = Transaction(nextId++, amount, category, isIncome)
        transactions.add(t)
        return t
    }

    fun balance(): Double = transactions.sumOf { if (it.isIncome) it.amount else -it.amount }

    fun summaryByCategory(): Map<String, Double> =
        transactions.groupBy { it.category }.mapValues { (_, list) -> list.sumOf { if (it.isIncome) it.amount else -it.amount } }

    fun save() = File(path).bufferedWriter().use { w ->
        transactions.forEach { w.write("${it.id},${it.amount},${it.category},${it.isIncome}\n") }
    }

    private fun load() = File(path).readLines().filter { it.isNotBlank() }.forEach { line ->
        val (id, amount, category, isIncome) = line.split(",")
        transactions.add(Transaction(id.toInt(), amount.toDouble(), category, isIncome.toBoolean()))
        nextId = maxOf(nextId, id.toInt() + 1)
    }
}

class FinanceController(private val repo: FinanceRepository, private val scope: CoroutineScope) {
    private val _balance = MutableStateFlow(repo.balance())
    val balance: StateFlow<Double> = _balance

    fun addTransaction(amount: Double, category: String, isIncome: Boolean) = scope.launch {
        repo.add(amount, category, isIncome)
        _balance.value = repo.balance()
    }

    fun report(): String = "Balance: ${repo.balance()}\n" +
        repo.summaryByCategory().entries.joinToString("\n") { "${it.key}: ${it.value}" }

    fun persist() = repo.save()
}

fun main() = runBlocking {
    val repo = FinanceRepository("finance.csv")
    val controller = FinanceController(repo, this)

    val watcher = launch { controller.balance.collect { println("Balance now: $it") } }

    controller.addTransaction(50000.0, "Salary", true).join()
    controller.addTransaction(3000.0, "Groceries", false).join()
    controller.addTransaction(1200.0, "Transport", false).join()

    println(controller.report())
    controller.persist()

    watcher.cancel()
}
