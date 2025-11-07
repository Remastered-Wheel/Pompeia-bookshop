package com.cucarell.bookshop.bookList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookListViewModel(
    private val bookService: BookService,
) : ViewModel() {
    var onSaveBookClick: () -> Unit = {}
    private val _state: MutableStateFlow<BookListState> = MutableStateFlow(BookListState())
    val state: StateFlow<BookListState> = _state
        .onStart { fetchBooks() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), _state.value)

    fun onEvent(event: BookListEvent) = when (event) {
        BookListEvent.OnSaveBookClick -> saveBookEvent()
    }

    private fun fetchBooks() {
        if (state.value.isInitialized) return

        viewModelScope.launch {
            val list: List<Book> = bookService.getBooks().toList()
            _state.update {
                it.copy(
                    isInitialized = true,
                    books = list,
                )
            }
        }
    }

    // TODO remove (?)
    private fun saveBookEvent() {
        onSaveBookClick()
        _state.update { it.copy(isInitialized = false) }
    }
}
