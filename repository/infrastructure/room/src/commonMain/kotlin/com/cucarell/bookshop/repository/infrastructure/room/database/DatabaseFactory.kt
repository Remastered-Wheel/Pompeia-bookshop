package com.cucarell.bookshop.repository.infrastructure.room.database

import androidx.room.RoomDatabase

expect class DatabaseFactory{
    fun create(): RoomDatabase.Builder<BookDatabase>
}
