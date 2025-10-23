package com.cucarell.bookshop.saveBook

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cucarell.bookshop.repository.application.BookService
import kotlinx.coroutines.launch

class SaveBookViewModel(
    private val bookService: BookService,
    private val returnFunction: () -> Boolean,
) : ViewModel() {
    val state: SaveBookStates = SaveBookStates()

    fun onEvent(event: SaveBookEvent): Unit = when (event) {
        SaveBookEvent.Return -> { returnFunction() ; Unit }
        is SaveBookEvent.SaveBook -> {
            viewModelScope.launch { bookService.saveBook(event.book) }
            Unit
        }
    }
}
