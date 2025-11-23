package com.cucarell.bookshop.saveBook.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import com.cucarell.bookshop.saveBook.event.SaveBookEvent
import com.cucarell.bookshop.saveBook.event.SaveBookViewModelEvent
import com.cucarell.bookshop.saveBook.state.SaveBookHolderState
import com.cucarell.bookshop.saveBook.state.SaveBookHolderStateSaver
import com.cucarell.bookshop.saveBook.state.SaveBookState

@Composable
fun SaveBookStateHolder(
    viewModel: SaveBookViewModel,
    onReturnClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val holderState = rememberSaveable(saver = SaveBookHolderStateSaver) { SaveBookHolderState() }
    val state = SaveBookState(
        viewModel = viewModel.state.collectAsState(),
        holder = holderState
    )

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
            else -> viewModel.onEvent(event)
        }
    }

    SaveBookContentRoot(
        state = state,
        onEvent = onEvent,
        modifier = modifier,
    )
}
