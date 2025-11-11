package com.cucarell.bookshop.repository.application

import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.domain.BookRepository
import kotlinx.coroutines.flow.Flow

class BookService(
    private val bookRepository: BookRepository,
) {
    suspend fun saveBook(book: Book): Unit = bookRepository.saveBook(book)
    fun getBooks(): Flow<List<Book>> = bookRepository.getBooks()
}
