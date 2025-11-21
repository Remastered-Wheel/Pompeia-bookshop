package com.cucarell.bookshop.di

import co.touchlab.kermit.Logger
import co.touchlab.kermit.LoggerConfig
import co.touchlab.kermit.StaticConfig
import co.touchlab.kermit.koin.getLoggerWithTag
import com.cucarell.bookshop.bookList.BookListViewModel
import com.cucarell.bookshop.repository.application.di.repositoryApplicationModule
import com.cucarell.bookshop.repository.infrastructure.room.di.repositoryRoomModule
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val modules = module {
    includes(
        repositoryApplicationModule,
        repositoryRoomModule,
    )
    factory { (tag: String) -> Logger.withTag(tag) }
    singleOf<LoggerConfig>(::StaticConfig)

    viewModelOf(::SaveBookViewModel)
    viewModel { BookListViewModel(bookService = get(), log = getLoggerWithTag("BookList")) }
}
