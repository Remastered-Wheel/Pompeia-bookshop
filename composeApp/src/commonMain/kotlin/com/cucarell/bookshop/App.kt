package com.cucarell.bookshop

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.repository.infrastructure.inMemory.BookRepositoryInMemory
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        val bookService: BookService = BookService(BookRepositoryInMemory())
        val bookList: MutableList<Book> = remember { mutableStateListOf() }
        val navController = rememberNavController()
        val scope = rememberCoroutineScope()

        LaunchedEffect(Unit) {
            initBooks(bookService, bookList)
        }

        NavHost(navController = navController, startDestination = BookListNav) {
            composable<BookListNav> {
                BookList(
                    bookList = bookList,
                    addNewBook = { navController.navigate(route = NewBookNav) })
            }
            composable<NewBookNav> { BookCreator(bookService, bookList, navController, scope) }
        }
    }
}

@Serializable
object BookListNav

@Serializable
object NewBookNav

suspend fun initBooks(bookService: BookService, bookList: MutableList<Book>) {
    sampleBooks.forEach { book: Book ->
        bookService.saveBook(book)
        refreshList(bookService, bookList)
        delay(3_000)
    }
}
