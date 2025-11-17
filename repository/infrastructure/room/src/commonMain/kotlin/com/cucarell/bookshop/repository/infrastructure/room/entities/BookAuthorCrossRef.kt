package com.cucarell.bookshop.repository.infrastructure.room.entities

import androidx.room.Entity

@Entity(
    tableName = "book_author_cross_ref",
    primaryKeys = ["bookIsbn", "authorId"],
)
data class BookAuthorCrossRef(
    val bookIsbn: String,
    val authorId: Long,
)
