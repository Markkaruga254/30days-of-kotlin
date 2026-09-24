import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun fetchUser(): String {
    delay(1000)
    return "User data"
}

suspend fun fetchPosts(): String {
    delay(1000)
    return "Posts data"
}

fun main() = runBlocking {
    val sequentialTime = measureTimeMillis {
        val user = fetchUser()
        val posts = fetchPosts()
        println("$user, $posts")
    }
    println("Sequential: ${sequentialTime}ms")

    val concurrentTime = measureTimeMillis {
        val userDeferred = async { fetchUser() }
        val postsDeferred = async { fetchPosts() }
        println("${userDeferred.await()}, ${postsDeferred.await()}")
    }
    println("Concurrent: ${concurrentTime}ms")
}
