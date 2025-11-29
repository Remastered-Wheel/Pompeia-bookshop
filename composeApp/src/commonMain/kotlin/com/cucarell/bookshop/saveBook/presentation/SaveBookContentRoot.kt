package com.cucarell.bookshop.saveBook.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import com.cucarell.bookshop.saveBook.event.SaveBookEvent
import com.cucarell.bookshop.saveBook.state.SaveBookHolderState
import com.cucarell.bookshop.saveBook.state.SaveBookViewModelState
import com.cucarell.bookshop.utils.presentation.ErrorScreen
import com.cucarell.bookshop.utils.presentation.IsSavingScreen

@Composable
fun SaveBookContentRoot(
    viewModelState: State<SaveBookViewModelState>,
    holderState: SaveBookHolderState,
    onEvent: (SaveBookEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val error = viewModelState.value.error

    when {
        error != null -> ErrorScreen(
            message = error,
            modifier = modifier,
            onDismissClick = { onEvent(SaveBookEvent.OnDismissError) },
        )

        viewModelState.value.isSaving -> IsSavingScreen(modifier = modifier)

        else -> SaveBookScreen(
            state = holderState,
            authors = viewModelState.value.authors,
            onEvent = onEvent,
            modifier = modifier,
        )
    }
}
