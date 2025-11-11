package com.cucarell.bookshop.di

import com.cucarell.bookshop.bookList.BookListViewModel
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.repository.infrastructure.room.di.repositoryRoomModule
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val modules = module {
    includes(
        repositoryRoomModule,
    )
    singleOf(::BookService)
    viewModelOf(::SaveBookViewModel)
    viewModelOf(::BookListViewModel)
}
