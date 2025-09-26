package com.cucarell.bookshop.repository.infrastructure.inMemory

import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.domain.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class BookRepositoryInMemory : BookRepository {
    private val books: MutableList<Book> = mutableListOf()

    override suspend fun saveBook(book: Book): Unit {
        books.add(book)
    }

    override fun getBooks(): Flow<Book> = flow {
        books.forEach { book: Book -> emit(book) }
    }
}
