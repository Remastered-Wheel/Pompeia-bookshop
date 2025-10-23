package com.cucarell.bookshop.saveBook

import com.cucarell.bookshop.domain.Book

sealed interface SaveBookEvent {
    data class SaveBook(val book: Book): SaveBookEvent
    object Return: SaveBookEvent
}
