package com.cucarell.bookshop.saveBook.event

import com.cucarell.bookshop.domain.Book

sealed interface SaveBookEvent {
    data class OnSaveBookClick(val book: Book) : SaveBookEvent
    object OnReturnClick : SaveBookEvent
    object OnDismissError : SaveBookEvent
}
