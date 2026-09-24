class HtmlBuilder {
    private val content = StringBuilder()
    fun body(block: BodyBuilder.() -> Unit) {
        content.append("<body>")
        content.append(BodyBuilder().apply(block).build())
        content.append("</body>")
    }
    fun build(): String = content.toString()
}

class BodyBuilder {
    private val content = StringBuilder()
    fun p(text: String) { content.append("<p>$text</p>") }
    fun build(): String = content.toString()
}

fun html(block: HtmlBuilder.() -> Unit): String {
    val builder = HtmlBuilder()
    builder.block()
    return "<html>${builder.build()}</html>"
}

fun main() {
    val page = html {
        body {
            p("Hello, Kotlin DSLs")
            p("This is how Compose thinks")
        }
    }
    println(page)
}
