package com.cucarell.bookshop.bookList

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun BookList(
    bookList: MutableList<Book>,
    saveBook: () -> Unit
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = saveBook) {
                Text("Nou llibre")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            items(
                items = bookList,
                // TODO key = { book: Book -> book.isbn }
            ) { book: Book ->
                // TODO ListItem
                GetBookCard(book)
            }
        }
    }
}

suspend fun refreshList(
    bookService: BookService,
    bookList: MutableList<Book>,
) {
    bookList.clear()
    bookService
        .getBooks()
        .collect { book: Book -> bookList.add(book) }
}

@Composable
fun GetBookCard(book: Book, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .padding(horizontal = 7.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = book.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = book.authors.joinToString(),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
@Preview
private fun ShowInList() {
    LazyColumn {
        items(
            items = sampleBooks,
            key = { book: Book -> book.isbn }
        ) { book: Book ->
            GetBookCard(book, Modifier.width(450.dp))
        }
    }
}

val sampleBooks = listOf(
    Book(
        isbn = "9788424931926",
        title = "Elementos. Libros I-IV",
        authors = listOf("Euclides")
    ),
    Book(
        isbn = "9780761152682",
        title = "What to Expect When You're Expecting",
        authors = listOf("Heidi Murkoff", "Sharon Mazel")
    ),
)
