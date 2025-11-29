package com.cucarell.bookshop.repository.application

import co.touchlab.kermit.Logger
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.domain.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import java.time.LocalDate
import kotlin.time.Duration
import kotlin.time.TimedValue
import kotlin.time.measureTime
import kotlin.time.measureTimedValue

class BookService(
    private val bookRepository: BookRepository,
    private val log: Logger,
) {
    suspend fun saveBook(book: Book): Unit = saveBookLog(book, bookRepository::saveBook)
    fun getBooks(): Flow<List<Book>> = getBooksLog(bookRepository::getBooks)
    suspend fun getAuthorsName(query: String): List<String> = bookRepository.getAuthorsName(query)

    // TODO wrapper for log
    private suspend inline fun saveBookLog(book: Book, function: suspend (book: Book) -> Unit) {
        log.d { "Saving book: $book in ${LocalDate.now()}" }

        try {
            val duration: Duration = measureTime {
                function(book)
            }

            log.i { "Book $book saved in $duration" }
        } catch (exception: Exception) {
            log.e(exception) { "Error saving book $book" }
            throw exception
        }
    }

    // TODO FlowLogger
    private inline fun getBooksLog(function: () -> Flow<List<Book>>): Flow<List<Book>> {
        log.d { "Getting books" }

        val timeValue: TimedValue<Flow<List<Book>>> = measureTimedValue {
            function()
        }

        log.i { "Get the books in ${timeValue.duration}" }
        return timeValue.value
            .catch { exception: Throwable ->
                log.e(exception) { "Error getting books" }
                throw exception
            }
    }
}
