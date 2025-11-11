package com.cucarell.bookshop.repository.infrastructure.room.database

import androidx.room.Room
import androidx.room.RoomDatabase
import java.io.File

actual class DatabaseFactory {
    actual fun create(): RoomDatabase.Builder<BookDatabase> {
        val os = System.getProperty("os.name").lowercase()
        val userHome = System.getProperty("user.home")
        val appDataDir = when {
            os.contains("win") -> File(System.getenv("APPDATA"), "Bookshop")
            os.contains("mac") -> File(userHome, "Library/Application Support/Bookshop")
            else -> File(userHome, ".local/share/Bookshop")
        }

        if (!appDataDir.exists()) {
            appDataDir.mkdirs()
        }

        val dbFile = File(appDataDir, BookDatabase.DB_NAME)
        return Room.databaseBuilder(dbFile.absolutePath)
    }
}
