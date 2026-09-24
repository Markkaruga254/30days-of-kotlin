data class Employee(val name: String, val department: String, val salary: Double)

fun main() {
    val employees = listOf(
        Employee("Mark", "Engineering", 80000.0),
        Employee("Ali", "Sales", 45000.0),
        Employee("Sue", "Engineering", 60000.0),
        Employee("Ken", "Sales", 55000.0)
    )

    val highEarners = employees.filter { it.salary > 50000 }
    val totalPayroll = employees.sumOf { it.salary }
    val byDept = employees.groupBy { it.department }.mapValues { (_, list) -> list.sumOf { it.salary } }
    val topEarner = employees.maxByOrNull { it.salary }

    println(highEarners.map { it.name })
    println("Total: $totalPayroll")
    println(byDept)
    println("Top: ${topEarner?.name}")
}
