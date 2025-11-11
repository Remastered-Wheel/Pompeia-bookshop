package com.cucarell.bookshop.repository.infrastructure.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "authors")
data class AuthorEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name: String,
)
