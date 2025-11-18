package com.cucarell.bookshop.repository.application.di

import co.touchlab.kermit.koin.getLoggerWithTag
import com.cucarell.bookshop.repository.application.BookService
import org.koin.core.module.Module
import org.koin.dsl.module

val repositoryApplicationModule: Module = module {
    single {
        BookService(
            bookRepository = get(),
            log = getLoggerWithTag("BookService")
        )
    }
}
