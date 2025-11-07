package com.cucarell.bookshop.bookList

sealed interface BookListEvent {
    object OnSaveBookClick: BookListEvent
}
