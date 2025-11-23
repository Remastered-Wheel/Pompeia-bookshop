package com.cucarell.bookshop.saveBook.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.cucarell.bookshop.utils.presentation.ErrorScreen
import com.cucarell.bookshop.utils.presentation.IsLoadingScreen
import com.cucarell.bookshop.saveBook.event.SaveBookEvent
import com.cucarell.bookshop.saveBook.state.SaveBookState

@Composable
fun SaveBookContentRoot(
    state: SaveBookState,
    onEvent: (SaveBookEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val error = state.viewModel.value.error

    when {
        error != null -> ErrorScreen(
            message = error,
            modifier = modifier,
            onDismissClick = { onEvent(SaveBookEvent.OnDismissError) },
        )

        state.viewModel.value.isSaving -> IsLoadingScreen(modifier = modifier)
        else -> SaveBookScreen(
            state = state.holder,
            onEvent = onEvent,
            modifier = modifier,
        )
    }
}
