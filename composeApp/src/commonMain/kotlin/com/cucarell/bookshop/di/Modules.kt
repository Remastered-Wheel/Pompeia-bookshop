package com.cucarell.bookshop.di

import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.repository.domain.BookRepository
import com.cucarell.bookshop.repository.infrastructure.inMemory.BookRepositoryInMemory
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module

val modules = module {
    singleOf(::BookService)
    singleOf(::BookRepositoryInMemory).bind<BookRepository>()
    singleOf(::BookRepositoryInMemory)
    //viewModelOf(::SaveBookViewModel)
    viewModel { parameters ->
        SaveBookViewModel(
            bookService = get(),
            returnFunction = parameters.get<() -> Unit>(),
        )
    }
}
