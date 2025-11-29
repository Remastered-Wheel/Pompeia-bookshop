package com.cucarell.bookshop.saveBook

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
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
    private val _oneShotEvent = MutableSharedFlow<SaveBookViewModelEvent>()
    val oneShotEvent = _oneShotEvent.asSharedFlow()

    private val _state: MutableStateFlow<SaveBookViewModelState> =
        MutableStateFlow(SaveBookViewModelState())
    val state: StateFlow<SaveBookViewModelState> = _state.asStateFlow()

    fun onEvent(event: SaveBookEvent): Unit = when (event) {
        SaveBookEvent.OnDismissError -> onDismissError()
        is SaveBookEvent.OnSaveBookClick -> onSaveBookClick(event.bookData)
        is SaveBookEvent.OnAddAuthor -> onAddAuthor(event.author)
        is SaveBookEvent.OnRemoveAuthorClick -> onRemoveAuthor(event.authorName)
        else -> onNavigationEventReceived(event)
    }

    private fun onSaveBookClick(bookData: SaveBookData) {
        _state.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            try {
                bookService.saveBook(bookData.toBook())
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

    private fun onAddAuthor(author: String) {
        _state.update { it.copy(authors = it.authors + author) }
    }

    private fun onRemoveAuthor(authorName: String) {
        _state.update { it.copy(authors = it.authors - authorName) }
    }

    private fun onNavigationEventReceived(event: SaveBookEvent) {
        val errorMessage = "Unexpected: The navigation event '${event::class.simpleName}' " +
                "was proceeded in the State Holder layer (Presentation)."

        log.e(errorMessage)
        _state.update {
            it.copy(
                error = "Application Error:\n$errorMessage",
                isSaving = false
            )
        }
    }
}
