package com.cucarell.bookshop.saveBook.saveBookAuthor.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorEvent
import com.cucarell.bookshop.saveBook.saveBookAuthor.SaveBookAuthorState
import com.cucarell.bookshop.utils.presentation.CenteredLazyColumnLayout
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SaveBookAuthorScreen(
    state: SaveBookAuthorState,
    onEvent: (SaveBookAuthorEvent) -> Unit,
    modifier: Modifier = Modifier,
    authorInputState: TextFieldState,
) {
    CenteredLazyColumnLayout(modifier = modifier) {
        item {
            TextField(
                state = authorInputState,
                label = { Text("Afegir autor") },
                inputTransformation = {
                    onEvent(SaveBookAuthorEvent.OnAuthorInputChanged(originalText.toString()))
                },
                lineLimits = TextFieldLineLimits.SingleLine,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
        }

        items(state.suggestedAuthors) { author: String ->
            ListItem(
                headlineContent = { Text(author) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        authorInputState.setTextAndPlaceCursorAtEnd(author)
                        onEvent(SaveBookAuthorEvent.OnAuthorInputChanged(author))
                    }
            )
        }

        item {
            ActionButtons(onEvent, modifier = Modifier.padding(top = 24.dp))
        }
    }
}

@Composable
private fun ActionButtons(
    onEvent: (SaveBookAuthorEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Button(
            onClick = { onEvent(SaveBookAuthorEvent.OnCancelClick) },
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error),
        ) {
            Text(
                "Cancelar",
                color = MaterialTheme.colorScheme.onError
            )
        }
        Button(
            onClick = { onEvent(SaveBookAuthorEvent.OnAddAuthorClick) },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Green,
                contentColor = Color.DarkGray
            )
        ) {
            Text("Afegir")
        }
    }
}

@Preview
@Composable
private fun SaveBookAuthorScreenPreview() {
    MaterialTheme {
        SaveBookAuthorScreen(
            state = SaveBookAuthorState(
                suggestedAuthors = listOf("Nadia Shammas", "Sara Alfageeh", "James Clear")
            ),
            onEvent = {},
            authorInputState = TextFieldState("Nadia")
        )
    }
}
