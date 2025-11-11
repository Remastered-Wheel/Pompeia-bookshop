package com.cucarell.bookshop.repository.infrastructure.room

import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.domain.BookRepository
import com.cucarell.bookshop.repository.infrastructure.room.dao.BookDao
import com.cucarell.bookshop.repository.infrastructure.room.entities.toBook
import com.cucarell.bookshop.repository.infrastructure.room.entities.toBookEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookRepositoryRoom(private val bookDao: BookDao) : BookRepository {
    override suspend fun saveBook(book: Book) = bookDao.upsert(book.toBookEntity())

    override fun getBooks(): Flow<List<Book>> = bookDao.getBooks()
        .map { books -> books.map { it.toBook() } }
}
