data class Task(val id: Int, val title: String, var done: Boolean = false, val priority: Int)

class TaskManager {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun add(title: String, priority: Int): Task =
        Task(nextId++, title, priority = priority).also { tasks.add(it) }

    fun markDone(id: Int): Boolean =
        tasks.find { it.id == id }?.apply { done = true } != null

    fun pending(): List<Task> = tasks.filter { !it.done }.sortedBy { it.priority }

    fun summary(): String = tasks.run {
        val doneCount = count { it.done }
        val pendingList = filter { !it.done }.joinToString { it.title }
        "Progress: $doneCount/${size} done. Pending: $pendingList"
    }
}

fun main() {
    val manager = TaskManager()
    manager.add("Finish Kotlin Day 21", 1)
    manager.add("Push to GitHub", 2)
    manager.add("Sleep before midnight", 3)

    manager.markDone(1)
    println(manager.summary())
    println(manager.pending().map { it.title })
}
