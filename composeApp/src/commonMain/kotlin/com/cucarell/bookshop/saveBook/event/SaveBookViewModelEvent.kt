package com.cucarell.bookshop.saveBook.event

sealed interface SaveBookViewModelEvent {
    object BookSaved : SaveBookViewModelEvent
}
