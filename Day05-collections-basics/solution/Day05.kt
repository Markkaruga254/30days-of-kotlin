fun main() {
    val tasks = mutableListOf("Study Kotlin", "Read docs", "Sleep")
    tasks.add("Build project")
    tasks.remove("Sleep")
    println("Has 'Read docs'? ${tasks.contains("Read docs")}")
    for ((index, task) in tasks.withIndex()) println("$index: $task")

    val priorities = mapOf("Study Kotlin" to 1, "Read docs" to 3, "Build project" to 2)
    priorities.toList().sortedBy { it.second }.forEach { (task, p) -> println("$p -> $task") }
}
