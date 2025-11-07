package com.cucarell.bookshop

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cucarell.bookshop.bookList.BookListScreenRoot
import com.cucarell.bookshop.bookList.BookListViewModel
import com.cucarell.bookshop.bookList.refreshList
import com.cucarell.bookshop.bookList.sampleBooks
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.saveBook.SaveBookScreenRoot
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()

        NavHost(navController = navController, startDestination = Route.BookList) {
            composable<Route.BookList> {
                val viewModel: BookListViewModel = koinViewModel()

                BookListScreenRoot(
                    viewModel = viewModel,
                    onSaveBookClick = { navController.navigate(route = Route.SaveBook) },
                )
            }
            composable<Route.SaveBook> {
                val viewModel: SaveBookViewModel = koinViewModel()

                SaveBookScreenRoot(
                    viewModel = viewModel,
                    onReturnClick = navController::navigateUp,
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
