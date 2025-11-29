package com.cucarell.bookshop.repository.domain

import com.cucarell.bookshop.domain.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    suspend fun saveBook(book: Book): Unit
    fun getBooks(): Flow<List<Book>>
    suspend fun getAuthorsName(query: String): List<String>
}
