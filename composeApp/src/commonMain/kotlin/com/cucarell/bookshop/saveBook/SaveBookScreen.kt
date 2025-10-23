package com.cucarell.bookshop.saveBook

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cucarell.bookshop.domain.Book
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SaveBookScreenRoot(
    viewModel: SaveBookViewModel,
    modifier: Modifier = Modifier,
) {
    SaveBookScreen(
        states = viewModel.state,
        onEvent = viewModel::onEvent,
        modifier = modifier,
    )
}

@Composable
fun SaveBookScreen(
    states: SaveBookStates,
    onEvent: (SaveBookEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(42.dp)
    ) {
        TextField(
            state = states.isbn,
            lineLimits = TextFieldLineLimits.SingleLine,
            label = { Text("ISBN") },
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            state = states.title,
            lineLimits = TextFieldLineLimits.SingleLine,
            label = { Text("Títol") },
            modifier = Modifier.fillMaxWidth(),
        )
        AuthorList(states.authors)
        NewAuthor(states.authors)
        EndButtons(states, onEvent)
    }
}

@Composable
private fun EndButtons(states: SaveBookStates, onEvent: (SaveBookEvent) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround

    ) {
        Button(
            onClick = { onEvent(SaveBookEvent.Return) },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text("Cancelar")
        }
        Button(
            onClick = {
                val book = Book(
                    isbn = states.isbn.toString(),
                    title = states.title.text.toString(),
                    authors = states.authors,
                )

                onEvent(SaveBookEvent.SaveBook(book))
                onEvent(SaveBookEvent.Return)
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
        ) {
            Text("Afegir llibre")
        }
    }
}

@Composable
fun AuthorList(authors: MutableList<String>, modifier: Modifier = Modifier) {
    if (authors.isEmpty()) {
        Text("No s'ha afegit cap autor.")
    } else {
        LazyColumn(modifier = modifier) {
            items(authors) { author ->
                ListItem(
                    headlineContent = { Text(author) },

                    modifier = Modifier.fillParentMaxWidth(),
                    trailingContent = {
                        IconButton(onClick = { authors.remove(author) }) {
                            Icon(
                                imageVector = Icons.Filled.Delete,
                                contentDescription = "Remove Author",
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
fun NewAuthor(authors: MutableList<String>, modifier: Modifier = Modifier) {
    var author: String by remember { mutableStateOf("") }

    Row(modifier = modifier) {
        TextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Nou actor") },
            modifier = Modifier.weight(0.6f)
        )
        Button(
            enabled = author.isNotBlank(),
            onClick = {
                authors.add(author)
                author = ""
            },
            modifier = Modifier.weight(0.4f)
            ) {
            Text("Afegir autor")
        }
    }

}

@Suppress("UnrememberedMutableState")
@Preview
@Composable
fun SaveBookScreenWithElementsPreview() {
    SaveBookScreen(
        states = SaveBookStates(
            isbn = TextFieldState("9788419202123"),
            title = TextFieldState("La Vall dels andosins"),
            authors = mutableStateListOf("Alan Ward", "Arnau"),
        ),
        {}
    )
}

@Suppress("UnrememberedMutableState")
@Preview
@Composable
fun SaveBookScreenWithoutElementsPreview() {
    SaveBookScreen(states = SaveBookStates(), {})
}
