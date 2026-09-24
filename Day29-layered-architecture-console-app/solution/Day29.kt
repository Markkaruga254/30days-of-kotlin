import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

data class Task(val id: Int, val title: String, val done: Boolean = false)

class TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    suspend fun addTask(title: String): Task {
        delay(50) // simulate IO
        val task = Task(nextId++, title)
        tasks.add(task)
        return task
    }

    suspend fun toggleDone(id: Int) {
        delay(50)
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) tasks[index] = tasks[index].copy(done = !tasks[index].done)
    }

    fun currentTasks(): List<Task> = tasks.toList()
}

class TaskController(private val repo: TaskRepository, private val scope: CoroutineScope) {
    private val _state = MutableStateFlow<List<Task>>(emptyList())
    val state: StateFlow<List<Task>> = _state

    fun addTask(title: String) = scope.launch {
        repo.addTask(title)
        _state.value = repo.currentTasks()
    }

    fun toggleDone(id: Int) = scope.launch {
        repo.toggleDone(id)
        _state.value = repo.currentTasks()
    }
}

fun main() = runBlocking {
    val controller = TaskController(TaskRepository(), this)

    val collector = launch {
        controller.state.collect { tasks -> println("STATE UPDATE: $tasks") }
    }

    controller.addTask("Finish 30 Days of Kotlin").join()
    controller.addTask("Install Android Studio").join()
    controller.toggleDone(1).join()

    delay(200)
    collector.cancel()
}
