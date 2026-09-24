data class Expense(val name: String, val amount: Double, val category: String)

fun totalOf(expenses: List<Expense>): Double = expenses.sumOf { it.amount }

fun totalByCategory(expenses: List<Expense>): Map<String, Double> =
    expenses.groupBy { it.category }.mapValues { (_, list) -> list.sumOf { it.amount } }

fun main() {
    val expenses = mutableListOf(
        Expense("Lunch", 350.0, "Food"),
        Expense("Bus fare", 100.0, "Transport"),
        Expense("Airtime", 200.0, "Utilities"),
        Expense("Dinner", 500.0, "Food")
    )
    println("Total: ${totalOf(expenses)}")
    totalByCategory(expenses).forEach { (cat, amt) -> println("$cat: $amt") }
}
