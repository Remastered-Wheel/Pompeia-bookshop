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
import androidx.compose.foundation.text.input.clearText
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.domain.ISBN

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
        AuthorList(authors = states.authors)
        NewAuthor(authors = states.authors, author = states.author)
        EndButtons(
            isbn = states.isbn.toString(),
            title = states.title.toString(),
            authors = states.authors,
            onEvent = onEvent
        )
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
fun NewAuthor(authors: MutableList<String>, author: TextFieldState, modifier: Modifier = Modifier) {
    Row(modifier = modifier) {
        TextField(
            state = author,
            label = { Text("Nou actor") },
            modifier = Modifier.weight(0.6f)
        )
        Button(
            enabled = author.text.isNotBlank(),
            onClick = {
                authors.add(author.text.toString())
                author.clearText()
            },
            modifier = Modifier.weight(0.4f)
        ) {
            Text("Afegir autor")
        }
    }

}

@Composable
private fun EndButtons(
    isbn: ISBN,
    title: String,
    authors: List<String>,
    onEvent: (SaveBookEvent) -> Unit
) {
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
                    isbn = isbn,
                    title = title,
                    authors = authors,
                )

                onEvent(SaveBookEvent.SaveBook(book))
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
        ) {
            Text("Afegir llibre")
        }
    }
}
