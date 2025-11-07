package com.cucarell.bookshop.saveBook

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import kotlinx.coroutines.launch

class SaveBookViewModel(
    private val bookService: BookService,
) : ViewModel() {
    var onReturnClick: () -> Unit = {}
    val states = SaveBookStates()

    fun onEvent(event: SaveBookEvent): Unit = when (event) {
        SaveBookEvent.OnReturnClick -> onReturnClick()
        is SaveBookEvent.OnSaveBookClick -> onSaveBookClick(event.book)
    }

    private fun onSaveBookClick(book: Book) {
        viewModelScope.launch { bookService.saveBook(book) }
        onReturnClick()
    }
}
