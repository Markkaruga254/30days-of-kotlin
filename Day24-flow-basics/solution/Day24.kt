import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun numberStream(): Flow<Int> = flow {
    for (i in 1..5) {
        delay(200)
        emit(i)
    }
}

fun main() = runBlocking {
    numberStream().collect { println("Value: $it") }

    numberStream()
        .map { it * it }
        .filter { it % 2 == 0 }
        .collect { println("Transformed: $it") }
}
