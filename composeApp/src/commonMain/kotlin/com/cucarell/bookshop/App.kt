package com.cucarell.bookshop

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cucarell.bookshop.bookList.BookListScreenRoot
import com.cucarell.bookshop.bookList.BookListViewModel
import com.cucarell.bookshop.saveBook.SaveBookScreenRoot
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() = MaterialTheme {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Route.BookList) {
        composable<Route.BookList> { BookListSetup { navController.navigate(route = Route.SaveBook) } }
        composable<Route.SaveBook> { SaveBookSetup(navController::navigateUp) }
    }
}

@Composable
private fun BookListSetup(onSaveBookClick: () -> Unit) {
    val viewModel: BookListViewModel = koinViewModel()

    BookListScreenRoot(
        viewModel = viewModel,
        onSaveBookClick = onSaveBookClick,
    )
}

@Composable
private fun SaveBookSetup(onReturnClick: () -> Unit) {
    val viewModel: SaveBookViewModel = koinViewModel()

    SaveBookScreenRoot(
        viewModel = viewModel,
        onReturnClick = onReturnClick,
    )
}
