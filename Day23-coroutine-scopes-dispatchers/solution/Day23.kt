import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch(Dispatchers.Default) {
        var progress = 0
        while (isActive && progress < 100) {
            delay(100)
            progress += 10
            println("Downloading... $progress%")
        }
    }
    delay(500)
    job.cancel()
    println("Download cancelled at ~50%")
    job.join()
}
