import kotlinx.coroutines.*

data class User(val id: Int, val name: String)

interface UserRepository {
    suspend fun getUser(id: Int): Result<User>
}

class RemoteUserRepository : UserRepository {
    override suspend fun getUser(id: Int): Result<User> {
        delay(500)
        return if (id == 1) Result.success(User(1, "Mark"))
        else Result.failure(NoSuchElementException("User $id not found"))
    }
}

class FakeUserRepository : UserRepository {
    override suspend fun getUser(id: Int): Result<User> = Result.success(User(id, "Test User $id"))
}

suspend fun printUser(repo: UserRepository, id: Int) {
    repo.getUser(id)
        .onSuccess { println("Found: ${it.name}") }
        .onFailure { println("Error: ${it.message}") }
}

fun main() = runBlocking {
    printUser(RemoteUserRepository(), 1)
    printUser(RemoteUserRepository(), 2)
    printUser(FakeUserRepository(), 99)
}
