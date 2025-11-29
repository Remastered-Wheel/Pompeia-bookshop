package com.cucarell.bookshop.saveBook.saveBookAuthor.presentation

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorState
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorViewModel
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorEvent

@Composable
fun SaveBookAuthorStateHolder(
    viewModel: SaveBookAuthorViewModel,
    onReturnClick: () -> Unit,
    onSaveAuthor: (String) -> Boolean,
    modifier: Modifier = Modifier,
) {
    val state: SaveBookAuthorState by viewModel.state.collectAsStateWithLifecycle()
    val authorInputState = rememberSaveable(saver = TextFieldState.Saver) { TextFieldState() }

    val onEvent: (SaveBookAuthorEvent) -> Unit = { event ->
        when (event) {
            SaveBookAuthorEvent.OnCancelClick -> onReturnClick()
            SaveBookAuthorEvent.OnAddAuthorClick -> onSaveAuthor(authorInputState.text.toString())
            else -> viewModel.onEvent(event)
        }
    }

    SaveBookAuthorContentRoot(
        state = state,
        authorInputState = authorInputState,
        onEvent = onEvent,
        modifier = modifier,
    )
}
