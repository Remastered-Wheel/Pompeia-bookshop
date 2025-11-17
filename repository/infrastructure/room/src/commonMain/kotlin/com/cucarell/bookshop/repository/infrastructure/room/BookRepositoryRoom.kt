package com.cucarell.bookshop.repository.infrastructure.room

import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.domain.BookRepository
import com.cucarell.bookshop.repository.infrastructure.room.dao.BookDao
import com.cucarell.bookshop.repository.infrastructure.room.entities.AuthorEntity
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookAuthorCrossRef
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookEntity
import com.cucarell.bookshop.repository.infrastructure.room.mappers.toAuthorEntity
import com.cucarell.bookshop.repository.infrastructure.room.mappers.toBookEntity
import com.cucarell.bookshop.repository.infrastructure.room.mappers.toBookList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookRepositoryRoom(private val bookDao: BookDao) : BookRepository {
    override suspend fun saveBook(book: Book) {
        bookDao.upsertBook(book.toBookEntity())
        bookDao.insertAuthors(book.authors.map { it.toAuthorEntity() })

        bookDao.deleteCrossRefsForBook(book.isbn)
        bookDao.getAllAuthorsId(book.authors)
            .map { authorId -> BookAuthorCrossRef(bookIsbn = book.isbn, authorId = authorId) }
            .let { crossRefs -> bookDao.insertBookAuthorCrossRefs(crossRefs) }
    }

    override fun getBooks(): Flow<List<Book>> = bookDao.getBookWithAuthors()
        .map { books: Map<BookEntity, List<AuthorEntity>> -> books.toBookList() }
}
