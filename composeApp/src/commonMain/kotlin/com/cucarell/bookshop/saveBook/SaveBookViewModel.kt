package com.cucarell.bookshop.saveBook

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cucarell.bookshop.repository.application.BookService
import kotlinx.coroutines.launch

class SaveBookViewModel(
    private val bookService: BookService,
    private val returnFunction: () -> Unit,
) : ViewModel() {
    val state = SaveBookStates()
    val isbn: TextFieldState = TextFieldState()
    val title: TextFieldState = TextFieldState()
    val authors: SnapshotStateList<String> = mutableStateListOf()

    fun onEvent(event: SaveBookEvent): Unit = when (event) {
        SaveBookEvent.Return -> returnFunction()
        is SaveBookEvent.SaveBook -> {
            viewModelScope.launch { bookService.saveBook(event.book) }
            returnFunction()
        }
    }
}
