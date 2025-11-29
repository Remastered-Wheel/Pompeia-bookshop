package com.cucarell.bookshop.saveBook.event

import com.cucarell.bookshop.saveBook.SaveBookData

sealed interface SaveBookEvent {
    data class OnAddAuthor(val author: String) : SaveBookEvent
    data class OnRemoveAuthorClick(val authorName: String) : SaveBookEvent
    data class OnSaveBookClick(val bookData: SaveBookData) : SaveBookEvent
    object OnSaveAuthorClick : SaveBookEvent
    object OnDismissError : SaveBookEvent
    object OnReturnClick : SaveBookEvent
}
