package com.cucarell.bookshop.saveBook.saveBookAuthor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorEvent
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update

class SaveBookAuthorViewModel(
    private val bookService: BookService,
    private val log: Logger,
) : ViewModel() {
    private val _state = MutableStateFlow(SaveBookAuthorState())
    val state: StateFlow<SaveBookAuthorState> = _state.asStateFlow()

    init {
        setupAuthorAutocompletePipeline()
    }

    fun onEvent(event: SaveBookAuthorEvent): Unit = when (event) {
        is SaveBookAuthorEvent.OnAuthorInputChanged -> onAuthorInputChanged(event.input)
        SaveBookAuthorEvent.OnAddAuthorClick -> onNavigationEventReceived(event)
        SaveBookAuthorEvent.OnCancelClick -> onNavigationEventReceived(event)
        SaveBookAuthorEvent.OnDismissError -> _state.update { it.copy(error = null) }
    }

    private fun onAuthorInputChanged(input: String) {
        _state.update { it.copy(authorInput = input) }
    }

    @OptIn(FlowPreview::class)
    private fun setupAuthorAutocompletePipeline() = state
        .map { it.authorInput }
        .debounce(300)
        .filter { query: String -> query.length > 2 }
        .map { query: String -> bookService.getAuthorsName(query) }
        .onEach { authors: List<String> ->
            _state.update { it.copy(suggestedAuthors = authors) }
        }
        .launchIn(viewModelScope)

    private fun onNavigationEventReceived(event: SaveBookAuthorEvent) {
        val errorMessage = "Unexpected: The navigation event '${event::class.simpleName}' " +
                "was proceeded in the State Holder layer (Presentation)."

        log.e(errorMessage)
        _state.update {
            it.copy(
                error = "Application Error:\n$errorMessage",
            )
        }
    }
}
