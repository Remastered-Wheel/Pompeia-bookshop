package com.cucarell.bookshop.saveBook.presentation

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cucarell.bookshop.saveBook.event.SaveBookEvent
import com.cucarell.bookshop.saveBook.state.SaveBookHolderState
import com.cucarell.bookshop.saveBook.toSaveBookData
import com.cucarell.bookshop.utils.presentation.CenteredColumnLayout
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SaveBookScreen(
    state: SaveBookHolderState,
    authors: List<String>,
    onEvent: (SaveBookEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    CenteredColumnLayout(modifier = modifier.verticalScroll(rememberScrollState())) {
        BookDetailsFormFields(state)
        Button(onClick = { onEvent(SaveBookEvent.OnSaveAuthorClick) }) {
            Text("Afegir autor")
        }
        AuthorList(
            authors = authors,
            onRemoveAuthor = { authorName -> onEvent(SaveBookEvent.OnRemoveAuthorClick(authorName)) },
        )
        EndButtons(
            onReturnClick = { onEvent(SaveBookEvent.OnReturnClick) },
            onSaveClick = { onEvent(SaveBookEvent.OnSaveBookClick(state.toSaveBookData(authors))) },
        )
    }
}

@Composable
private fun BookDetailsFormFields(state: SaveBookHolderState) {
    TextField(
        state = state.isbn,
        lineLimits = TextFieldLineLimits.SingleLine,
        label = { Text("ISBN") },
        modifier = Modifier
            .widthIn(max = 488.dp)
    )
    TextField(
        state = state.title,
        lineLimits = TextFieldLineLimits.SingleLine,
        label = { Text("Títol") },
        modifier = Modifier
            .widthIn(max = 488.dp)
            .padding(vertical = 16.dp),
    )
}

@Composable
private fun AuthorList(
    authors: List<String>,
    onRemoveAuthor: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val myModifier = modifier.padding(top = 24.dp)
    if (authors.isEmpty()) {
        Text(
            "No s'ha afegit cap autor.",
            modifier = myModifier
        )
    } else {
        LazyColumn(
            modifier = myModifier
                .heightIn(max = 200.dp)
                .border(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            items(authors) { author: String ->
                ListItem(
                    headlineContent = { Text(author) },
                    modifier = Modifier
                        .fillParentMaxWidth(),
                    trailingContent = {
                        IconButton(onClick = { onRemoveAuthor(author) }) {
                            Icon(
                                imageVector = Icons.Filled.Delete,
                                contentDescription = "Remove Author $author",
                                tint = MaterialTheme.colorScheme.error,
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun EndButtons(
    onReturnClick: () -> Unit,
    onSaveClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .padding(top = 24.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround

    ) {
        Button(
            onClick = onReturnClick,
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error),
        ) {
            Text(
                "Cancelar",
                color = MaterialTheme.colorScheme.onError
            )
        }
        Button(
            onClick = onSaveClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Green,
                contentColor = Color.DarkGray
            )
        ) {
            Text("Afegir llibre")
        }
    }
}

@Suppress("UnrememberedMutableState")
@Preview
@Composable
private fun SaveBookEmptyPreview() = MaterialTheme {
    SaveBookScreen(
        state = SaveBookHolderState(
            isbn = TextFieldState(""),
            title = TextFieldState(""),
        ),
        authors = emptyList(),
        onEvent = {},
    )
}

@Suppress("UnrememberedMutableState")
@Preview
@Composable
private fun SaveBookOneAuthorPreview() = MaterialTheme {
    val states = SaveBookHolderState(
        isbn = TextFieldState("9788418928710"),
        title = TextFieldState("Hàbits atòmics"),
    )

    SaveBookScreen(
        state = states,
        authors = listOf("James Clear"),
        onEvent = {},
    )
}

@Suppress("UnrememberedMutableState")
@Preview
@Composable
private fun SaveBookTwoAuthorsPreview() = MaterialTheme {
    val states = SaveBookHolderState(
        isbn = TextFieldState("9781536492309"),
        title = TextFieldState("Squire: A Graphic Novel"),
    )

    SaveBookScreen(
        state = states,
        authors = listOf("Nadia Shammas", "Sara Alfageeh"),
        onEvent = {},
    )
}
