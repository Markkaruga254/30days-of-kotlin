enum class OrderStatus { PENDING, SHIPPED, DELIVERED, CANCELLED }

sealed class NetworkResult {
    data class Success(val data: String) : NetworkResult()
    data class Error(val message: String) : NetworkResult()
    object Loading : NetworkResult()
}

fun handle(result: NetworkResult): String = when (result) {
    is NetworkResult.Success -> "Got data: ${result.data}"
    is NetworkResult.Error -> "Failed: ${result.message}"
    NetworkResult.Loading -> "Still loading..."
}

fun main() {
    println(handle(NetworkResult.Success("user profile")))
    println(handle(NetworkResult.Error("timeout")))
    println(handle(NetworkResult.Loading))
    println(OrderStatus.SHIPPED)
}
