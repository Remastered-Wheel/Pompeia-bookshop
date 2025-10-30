package com.cucarell.bookshop

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cucarell.bookshop.bookList.BookList
import com.cucarell.bookshop.bookList.refreshList
import com.cucarell.bookshop.bookList.sampleBooks
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.repository.infrastructure.inMemory.BookRepositoryInMemory
import com.cucarell.bookshop.saveBook.SaveBookScreenRoot
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
@Preview
fun App() {
    MaterialTheme {
        val bookService: BookService = BookService(BookRepositoryInMemory())
        val bookList: MutableList<Book> = remember { mutableStateListOf() }
        val navController = rememberNavController()

        LaunchedEffect(Unit) {
            initBooks(bookService, bookList)
        }

        NavHost(navController = navController, startDestination = Route.BookList) {
            composable<Route.BookList> {
                BookList(
                    bookList = bookList,
                    saveBook = { navController.navigate(route = Route.SaveBook) },
                )
            }
            composable<Route.SaveBook> {
                val viewModel: SaveBookViewModel = koinViewModel(
                    parameters = { parametersOf(navController::navigateUp) }
                )

                SaveBookScreenRoot(
                    viewModel = viewModel,
                )
            }
        }
    }
}

suspend fun initBooks(bookService: BookService, bookList: MutableList<Book>) {
    sampleBooks.forEach { book: Book ->
        bookService.saveBook(book)
        refreshList(bookService, bookList)
        delay(3_000)
    }
}
