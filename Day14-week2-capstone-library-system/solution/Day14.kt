abstract class LibraryItem(val title: String)
class Book(title: String, val author: String) : LibraryItem(title)
class Magazine(title: String, val issueNumber: Int) : LibraryItem(title)

sealed class BorrowResult {
    data class Success(val item: String) : BorrowResult()
    data class AlreadyBorrowed(val item: String) : BorrowResult()
    object NotFound : BorrowResult()
}

class Library {
    private val items = mutableListOf<LibraryItem>()
    private val borrowed = mutableSetOf<String>()

    fun addItem(item: LibraryItem) = items.add(item)

    fun borrow(title: String): BorrowResult {
        val item = items.find { it.title == title } ?: return BorrowResult.NotFound
        if (borrowed.contains(title)) return BorrowResult.AlreadyBorrowed(title)
        borrowed.add(title)
        return BorrowResult.Success(item.title)
    }

    fun returnItem(title: String) { borrowed.remove(title) }
}

fun main() {
    val library = Library()
    library.addItem(Book("Clean Code", "Robert Martin"))
    library.addItem(Magazine("Wired", 245))

    val results = listOf(library.borrow("Clean Code"), library.borrow("Clean Code"), library.borrow("Unknown"))
    results.forEach {
        when (it) {
            is BorrowResult.Success -> println("Borrowed: ${it.item}")
            is BorrowResult.AlreadyBorrowed -> println("Already out: ${it.item}")
            BorrowResult.NotFound -> println("Not found")
        }
    }
}
