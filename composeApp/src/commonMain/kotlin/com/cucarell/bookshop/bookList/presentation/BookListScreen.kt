package com.cucarell.bookshop.bookList.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.cucarell.bookshop.bookList.BookListEvent
import com.cucarell.bookshop.bookList.BookListState
import com.cucarell.bookshop.domain.Book
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun BookListScreen(
    state: BookListState,
    onEvent: (BookListEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { onEvent(BookListEvent.OnSaveBookClick) }) {
                Text("Nou llibre")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .padding(innerPadding)
        ) {
            items(
                items = state.books,
            ) { book: Book ->
                ListItem(
                    headlineContent = { Text(book.title) },
                    supportingContent = { Text(book.authors.joinToString()) },
                )
            }
        }
    }
}

@Preview
@Composable
private fun BookListEmptyPreview() = MaterialTheme {
    BookListScreen(
        state = BookListState(),
        onEvent = {},
    )
}
