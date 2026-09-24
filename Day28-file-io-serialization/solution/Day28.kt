import java.io.File

data class Task(val id: Int, val title: String, val done: Boolean)

fun saveTasks(tasks: List<Task>, path: String) {
    File(path).bufferedWriter().use { writer ->
        tasks.forEach { writer.write("${it.id},${it.title},${it.done}\n") }
    }
}

fun loadTasks(path: String): List<Task> =
    File(path).readLines().filter { it.isNotBlank() }.map { line ->
        val (id, title, done) = line.split(",")
        Task(id.toInt(), title, done.toBoolean())
    }

fun main() {
    val tasks = listOf(Task(1, "Learn Kotlin", true), Task(2, "Learn Android Studio", false))
    saveTasks(tasks, "tasks.csv")
    val loaded = loadTasks("tasks.csv")
    println(loaded)
}
