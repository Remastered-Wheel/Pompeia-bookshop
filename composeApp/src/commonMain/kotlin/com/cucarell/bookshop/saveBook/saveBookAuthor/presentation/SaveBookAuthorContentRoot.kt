package com.cucarell.bookshop.saveBook.saveBookAuthor.presentation

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorState
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorEvent
import com.cucarell.bookshop.utils.presentation.ErrorScreen
import com.cucarell.bookshop.utils.presentation.IsSavingScreen

@Composable
fun SaveBookAuthorContentRoot(
    state: SaveBookAuthorState,
    onEvent: (SaveBookAuthorEvent) -> Unit,
    modifier: Modifier = Modifier,
    authorInputState: TextFieldState
) {
    when {
        state.error != null -> ErrorScreen(
            message = state.error,
            modifier = modifier,
            onDismissClick = { onEvent(SaveBookAuthorEvent.OnDismissError) },
        )

        else -> SaveBookAuthorScreen(
            state = state,
            authorInputState = authorInputState,
            onEvent = onEvent,
            modifier = modifier,
        )
    }
}
