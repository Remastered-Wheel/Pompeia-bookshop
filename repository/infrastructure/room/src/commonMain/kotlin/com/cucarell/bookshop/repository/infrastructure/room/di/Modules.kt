package com.cucarell.bookshop.repository.infrastructure.room.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.cucarell.bookshop.repository.domain.BookRepository
import com.cucarell.bookshop.repository.infrastructure.room.BookRepositoryRoom
import com.cucarell.bookshop.repository.infrastructure.room.database.BookDatabase
import com.cucarell.bookshop.repository.infrastructure.room.database.DatabaseFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

internal expect val roomPlatformModule: Module

val repositoryRoomModule: Module = module {
    includes(roomPlatformModule)

    single {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    single { get<BookDatabase>().bookDao }

    singleOf(::BookRepositoryRoom).bind<BookRepository>()
}
