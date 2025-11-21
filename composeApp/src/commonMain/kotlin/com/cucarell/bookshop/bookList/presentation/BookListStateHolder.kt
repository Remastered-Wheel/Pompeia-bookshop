package com.cucarell.bookshop.bookList.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cucarell.bookshop.bookList.BookListEvent
import com.cucarell.bookshop.bookList.BookListViewModel

@Composable
fun BookListStateHolder(
    viewModel: BookListViewModel,
    modifier: Modifier = Modifier,
    onSaveBookClick: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val onEvent: (BookListEvent) -> Unit = { event ->
        when (event) {
            BookListEvent.OnSaveBookClick -> onSaveBookClick()
            else -> viewModel.onEvent(event)
        }
    }

    BookListContentRoot(
        state = state,
        onEvent = onEvent,
        modifier = modifier,
    )
}
