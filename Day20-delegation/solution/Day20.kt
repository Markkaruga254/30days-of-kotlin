import kotlin.properties.Delegates

class Report {
    val summary: String by lazy {
        println("Computing summary (only happens once)...")
        "Expensive report data"
    }
}

class Settings {
    var volume: Int by Delegates.observable(50) { _, old, new ->
        println("Volume changed from $old to $new")
    }
}

class SmartList(private val list: MutableList<Int>) : MutableList<Int> by list {
    override fun add(element: Int): Boolean {
        println("Adding $element")
        return list.add(element)
    }
}

fun main() {
    val report = Report()
    println(report.summary)
    println(report.summary) // computed only once

    val settings = Settings()
    settings.volume = 80

    val smart = SmartList(mutableListOf())
    smart.add(5)
    println(smart)
}
