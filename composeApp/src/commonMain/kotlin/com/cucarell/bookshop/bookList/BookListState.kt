package com.cucarell.bookshop.bookList

import com.cucarell.bookshop.domain.Book

data class BookListState(
    val isInitialized: Boolean = false,
    val books: List<Book> = emptyList(),
)
