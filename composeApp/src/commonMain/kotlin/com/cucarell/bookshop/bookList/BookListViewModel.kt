package com.cucarell.bookshop.bookList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update

class BookListViewModel(
    private val bookService: BookService,
) : ViewModel() {
    var onSaveBookClick: () -> Unit = {}
    private var observeBooksJob: Job? = null
    private val _state: MutableStateFlow<BookListState> = MutableStateFlow(BookListState())
    val state: StateFlow<BookListState> = _state.asStateFlow()

    init {
        fetchBooks()
    }

    fun onEvent(event: BookListEvent) = when (event) {
        BookListEvent.OnSaveBookClick -> onSaveBookClick()
    }

    private fun fetchBooks() {
        _state.update { it.copy(isLoading = true) }
        observeBooksJob?.cancel()

        observeBooksJob = bookService.getBooks()
            .catch { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "An unknown error occurred while fetching books.",
                    )
                }
            }
            .onEach { books: List<Book> ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        books = books,
                    )
                }
            }
            .launchIn(viewModelScope)
    }
}
