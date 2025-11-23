package com.cucarell.bookshop.bookList.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.cucarell.bookshop.bookList.BookListEvent
import com.cucarell.bookshop.bookList.BookListState
import com.cucarell.bookshop.utils.presentation.ErrorScreen
import com.cucarell.bookshop.utils.presentation.IsLoadingScreen


@Composable
fun BookListContentRoot(
    state: BookListState,
    onEvent: (BookListEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    when {
        state.error != null -> ErrorScreen(
            message = state.error,
            modifier = modifier,
            onRetryClick = { onEvent(BookListEvent.OnRetryClick) },
            onDismissClick = { onEvent(BookListEvent.OnDismissError) },
        )

        state.isLoading -> IsLoadingScreen(modifier = modifier)
        else -> BookListScreen(
            state = state,
            onEvent = onEvent,
            modifier = modifier,
        )
    }
}
