package com.cucarell.bookshop.repository.infrastructure.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey(autoGenerate = false)
    val isbn: String,
    val title: String,
)
