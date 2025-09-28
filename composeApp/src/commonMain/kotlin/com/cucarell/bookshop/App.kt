package com.cucarell.bookshop

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.repository.infrastructure.inMemory.BookRepositoryInMemory
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        val bookService: BookService = BookService(BookRepositoryInMemory())
        val bookList: MutableList<Book> = remember { mutableStateListOf() }
        val scope = rememberCoroutineScope()

        LaunchedEffect(Unit) {
            initBooks(bookService, bookList)
        }
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = {
                    scope.launch {
                        bookService.saveBook(sampleBooks.first())
                        refreshList(bookService, bookList)
                    }
                }) {
                    Text("new book")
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
                    GetBookCard(book)
                }
            }
        }
    }
}

private suspend fun refreshList(
    bookService: BookService,
    bookList: MutableList<Book>,
) {
    bookList.clear()
    bookService
        .getBooks()
        .collect { book: Book -> bookList.add(book) }
}

suspend fun initBooks(bookService: BookService, bookList: MutableList<Book>) {
    sampleBooks.forEach { book: Book ->
        bookService.saveBook(book)
        refreshList(bookService, bookList)
        delay(3_000)
    }
}
