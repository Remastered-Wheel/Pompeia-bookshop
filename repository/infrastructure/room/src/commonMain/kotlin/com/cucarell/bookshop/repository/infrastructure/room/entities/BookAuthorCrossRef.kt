package com.cucarell.bookshop.repository.infrastructure.room.entities

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Junction
import androidx.room.Relation

@Entity(
    tableName = "book_author_cross_ref",
    primaryKeys = ["bookIsbn", "authorId"],
)
data class BookAuthorCrossRef(
    val bookIsbn: String,
    val authorId: Long
)

data class BookWithAuthors(
    @Embedded
    val book: BookEntity,

    @Relation(
        parentColumn = "isbn",
        entity = AuthorEntity::class,
        entityColumn = "id",
        associateBy = Junction(
            value = BookAuthorCrossRef::class,
            parentColumn = "bookIsbn",
            entityColumn = "authorId",
        ),
    )
    val authors: List<AuthorEntity>,
)
