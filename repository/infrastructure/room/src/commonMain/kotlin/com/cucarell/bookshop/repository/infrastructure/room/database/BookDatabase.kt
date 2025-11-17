package com.cucarell.bookshop.repository.infrastructure.room.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import com.cucarell.bookshop.repository.infrastructure.room.dao.BookDao
import com.cucarell.bookshop.repository.infrastructure.room.entities.AuthorEntity
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookAuthorCrossRef
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookEntity

@Database(
    entities = [
        BookEntity::class,
        AuthorEntity::class,
        BookAuthorCrossRef::class,
    ],
    version = 1,
    exportSchema = true,
)
@ConstructedBy(BookDatabaseConstructor::class)
abstract class BookDatabase() : RoomDatabase() {
    abstract val bookDao: BookDao

    companion object {
        const val DB_NAME = "book.db"
    }
}
