package com.cucarell.bookshop.bookList

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cucarell.bookshop.domain.Book

@Composable
fun BookListScreenRoot(
    viewModel: BookListViewModel,
    modifier: Modifier = Modifier,
    onSaveBookClick: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    viewModel.onSaveBookClick = onSaveBookClick

    BookListScreen(
        state = state,
        onEvent = viewModel::onEvent,
        modifier = modifier,
    )
}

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
