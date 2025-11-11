package com.cucarell.bookshop.bookList

import com.cucarell.bookshop.domain.Book

data class BookListState(
    val isLoading: Boolean = true,
    val books: List<Book> = emptyList(),
    val error: String? = null,
)
