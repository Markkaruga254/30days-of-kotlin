class InvalidTransactionException(message: String) : Exception(message)

fun safeDivide(a: Int, b: Int): Result<Int> =
    if (b == 0) Result.failure(InvalidTransactionException("Cannot divide by zero"))
    else Result.success(a / b)

fun main() {
    safeDivide(10, 2)
        .onSuccess { println("Result: $it") }
        .onFailure { println("Error: ${it.message}") }

    safeDivide(10, 0)
        .onSuccess { println("Result: $it") }
        .onFailure { println("Error: ${it.message}") }
}
