class Config {
    var host: String = ""
    var port: Int = 0
    var useSsl: Boolean = false
}

fun main() {
    val config = Config().apply {
        host = "api.example.com"
        port = 443
        useSsl = true
    }

    val name: String? = "Mark"
    name?.let { println("Hello, $it") }

    val logged = config.also { println("Configured: ${it.host}:${it.port}") }

    val summary = config.run { "$host:$port (ssl=$useSsl)" }
    println(summary)

    with(config) {
        println("Host: $host")
        println("Port: $port")
    }
}
