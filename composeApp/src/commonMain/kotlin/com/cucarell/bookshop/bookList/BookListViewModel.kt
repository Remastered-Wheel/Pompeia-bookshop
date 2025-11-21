package com.cucarell.bookshop.bookList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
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
    private val log: Logger = Logger.withTag("BookList"),
) : ViewModel() {
    private var observeBooksJob: Job? = null
    private val _state: MutableStateFlow<BookListState> = MutableStateFlow(BookListState())
    val state: StateFlow<BookListState> = _state.asStateFlow()

    init {
        fetchBooks()
    }

    fun onEvent(event: BookListEvent): Unit = when (event) {
        BookListEvent.OnDismissError -> onDismissError()
        BookListEvent.OnRetryClick -> onRetryClick()
        BookListEvent.OnSaveBookClick -> onNavigationEventReceived(event)
    }

    private fun fetchBooks() {
        _state.update { it.copy(isLoading = true, error = null) }
        observeBooksJob?.cancel()

        observeBooksJob = bookService.getBooks()
            .catch { error ->
                log.e(error) { "Error fetching books" }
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

    private fun onDismissError() {
        log.w("Dismiss button clicked")
        _state.update { it.copy(error = null, isLoading = false) }
    }

    private fun onRetryClick() {
        log.w("Retry button clicked")
        fetchBooks()
    }

    private fun onNavigationEventReceived(event: BookListEvent) {
        val errorMessage = "FLOW VIOLATION: The navigation event '${event::class.simpleName}' " +
                "was mistakenly sent to the ViewModel. Navigation must be handled " +
                "in the State Holder/Controller layer (Presentation)."

        log.e(errorMessage)
        _state.update {
            it.copy(
                error = "Application Error: Failed to start screen. Please report this issue.",
                isLoading = false
            )
        }
    }
}
