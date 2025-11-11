package com.cucarell.bookshop.repository.infrastructure.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.cucarell.bookshop.domain.Book

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey(autoGenerate = false)
    val isbn: String,
    val title: String,
    val author: String?, // TODO
)

fun BookEntity.toBook(): Book = Book(
    isbn = isbn,
    title = title,
    authors = author?.let(::listOf) ?: emptyList(),
)

fun Book.toBookEntity(): BookEntity = BookEntity(
    isbn = isbn,
    title = title,
    author = authors.firstOrNull(),
)
