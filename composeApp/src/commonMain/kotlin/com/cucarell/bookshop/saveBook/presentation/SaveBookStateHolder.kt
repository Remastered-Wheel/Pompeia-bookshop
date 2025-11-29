package com.cucarell.bookshop.saveBook.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import com.cucarell.bookshop.saveBook.event.SaveBookEvent
import com.cucarell.bookshop.saveBook.event.SaveBookViewModelEvent
import com.cucarell.bookshop.saveBook.state.SaveBookHolderState
import com.cucarell.bookshop.saveBook.state.SaveBookHolderStateSaver
import com.cucarell.bookshop.saveBook.state.SaveBookViewModelState

@Composable
fun SaveBookStateHolder(
    viewModel: SaveBookViewModel,
    onReturnClick: () -> Unit,
    onSaveAuthor: () -> Unit,
    newAuthor: String?,
    modifier: Modifier = Modifier,
) {
    val holderState: SaveBookHolderState = rememberSaveable(saver = SaveBookHolderStateSaver) { SaveBookHolderState() }
    val viewModelState: State<SaveBookViewModelState> = viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(onReturnClick) {
        viewModel.oneShotEvent.collect { event: SaveBookViewModelEvent ->
            when (event) {
                SaveBookViewModelEvent.BookSaved -> onReturnClick()
            }
        }
    }

    val onEvent: (SaveBookEvent) -> Unit = { event ->
        when (event) {
            SaveBookEvent.OnReturnClick -> onReturnClick()
            SaveBookEvent.OnSaveAuthorClick -> onSaveAuthor()
            else -> viewModel.onEvent(event)
        }
    }

    LaunchedEffect(newAuthor) {
        if (newAuthor != null)
            onEvent(SaveBookEvent.OnAddAuthor(newAuthor))
    }

    SaveBookContentRoot(
        holderState = holderState,
        viewModelState = viewModelState,
        onEvent = onEvent,
        modifier = modifier,
    )
}
