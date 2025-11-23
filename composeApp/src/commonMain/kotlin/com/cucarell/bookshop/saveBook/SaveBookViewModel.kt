package com.cucarell.bookshop.saveBook

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.saveBook.event.SaveBookEvent
import com.cucarell.bookshop.saveBook.event.SaveBookViewModelEvent
import com.cucarell.bookshop.saveBook.state.SaveBookViewModelState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SaveBookViewModel(
    private val bookService: BookService,
    private val log: Logger,
) : ViewModel() {
    private val _state: MutableStateFlow<SaveBookViewModelState> =
        MutableStateFlow(SaveBookViewModelState())
    val state: StateFlow<SaveBookViewModelState> = _state.asStateFlow()

    private val _oneShotEvent = MutableSharedFlow<SaveBookViewModelEvent>()
    val oneShotEvent = _oneShotEvent.asSharedFlow()

    fun onEvent(event: SaveBookEvent): Unit = when (event) {
        SaveBookEvent.OnReturnClick -> onNavigationEventReceived(event)
        is SaveBookEvent.OnSaveBookClick -> onSaveBookClick(event.book)
        SaveBookEvent.OnDismissError -> onDismissError()
    }

    private fun onSaveBookClick(book: Book) {
        _state.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            try {
                bookService.saveBook(book)
                _oneShotEvent.emit(SaveBookViewModelEvent.BookSaved)
            } catch (e: Exception) {
                _state.update { it.copy(isSaving = false, error = e.message) }
            }
        }
    }

    private fun onDismissError() {
        log.w("Dismiss button clicked")
        _state.update { it.copy(error = null, isSaving = false) }
    }

    private fun onNavigationEventReceived(event: SaveBookEvent) {
        val errorMessage = "FLOW VIOLATION: The navigation event '${event::class.simpleName}' " +
                "was mistakenly sent to the ViewModel. Navigation must be handled " +
                "in the State Holder/Controller layer (Presentation)."

        log.e(errorMessage)
        _state.update {
            it.copy(
                error = "Application Error: Failed to start screen. Please report this issue.",
                isSaving = false
            )
        }
    }
}
