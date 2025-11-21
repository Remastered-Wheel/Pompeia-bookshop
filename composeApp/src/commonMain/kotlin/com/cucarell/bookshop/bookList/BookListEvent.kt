package com.cucarell.bookshop.bookList

sealed interface BookListEvent {
    object OnDismissError : BookListEvent
    object OnRetryClick : BookListEvent
    object OnSaveBookClick : BookListEvent
}
