package com.cucarell.bookshop.repository.infrastructure.room.mappers

import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.infrastructure.room.entities.AuthorEntity
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookEntity

fun Map<BookEntity, List<AuthorEntity>>.toBookList(): List<Book> =
    map { (book: BookEntity, authors: List<AuthorEntity>) ->
        Book(
            isbn = book.isbn,
            title = book.title,
            authors = authors.map(AuthorEntity::name)
        )
    }

fun Book.toBookEntity(): BookEntity =
    BookEntity(
        isbn = isbn,
        title = title,
    )

fun String.toAuthorEntity(): AuthorEntity =
    AuthorEntity(
        name = this.trim(),
        searchableName = this.trim().normalizeForSearch()
    )

expect fun String.normalizeForSearch(): String
