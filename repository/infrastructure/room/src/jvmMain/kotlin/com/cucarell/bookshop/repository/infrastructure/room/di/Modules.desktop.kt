package com.cucarell.bookshop.repository.infrastructure.room.di

import com.cucarell.bookshop.repository.infrastructure.room.database.DatabaseFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

internal actual val roomPlatformModule: Module = module {
    singleOf(::DatabaseFactory)
}
