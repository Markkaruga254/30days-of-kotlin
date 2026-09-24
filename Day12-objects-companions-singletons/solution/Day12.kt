object Logger {
    fun log(message: String) = println("[LOG] $message")
}

class User private constructor(val name: String, val age: Int) {
    companion object {
        fun fromCsv(line: String): User {
            val (name, age) = line.split(",")
            return User(name.trim(), age.trim().toInt())
        }
    }
}

fun main() {
    Logger.log("Starting app")
    val user = User.fromCsv("Mark, 21")
    Logger.log("Loaded user: ${user.name}, age ${user.age}")
}
