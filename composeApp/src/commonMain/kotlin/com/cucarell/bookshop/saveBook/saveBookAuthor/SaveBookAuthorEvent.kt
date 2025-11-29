package com.cucarell.bookshop.saveBook.saveBookAuthor

sealed interface SaveBookAuthorEvent {
    data class OnAuthorInputChanged(val input: String) : SaveBookAuthorEvent
    object OnAddAuthorClick : SaveBookAuthorEvent
    object OnCancelClick : SaveBookAuthorEvent
    object OnDismissError : SaveBookAuthorEvent
}
