package com.cucarell.bookshop

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import co.touchlab.kermit.Logger
import com.cucarell.bookshop.bookList.BookListViewModel
import com.cucarell.bookshop.bookList.presentation.BookListStateHolder
import com.cucarell.bookshop.saveBook.SaveBookViewModel
import com.cucarell.bookshop.saveBook.presentation.SaveBookStateHolder
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() = MaterialTheme {
    val navController = rememberNavController()
    val log = remember { Logger.withTag("Navigation") }

    val currentRoute by navController.currentBackStackEntryAsState()

    LaunchedEffect(currentRoute) {
        val destination = currentRoute?.destination?.route ?: "Unknown"
        log.i("Navigated to destination: $destination")
    }

    NavHost(navController = navController, startDestination = Route.BookList) {
        composable<Route.BookList> { BookListSetup { navController.navigate(route = Route.SaveBook) } }
        composable<Route.SaveBook> { SaveBookSetup(navController::navigateUp) }
    }
}

@Composable
private fun BookListSetup(onSaveBookClick: () -> Unit) {
    val viewModel: BookListViewModel = koinViewModel()

    BookListStateHolder(
        viewModel = viewModel,
        onSaveBookClick = onSaveBookClick,
    )
}

@Composable
private fun SaveBookSetup(onReturnClick: () -> Unit) {
    val viewModel: SaveBookViewModel = koinViewModel()

    SaveBookStateHolder(
        viewModel = viewModel,
        onReturnClick = onReturnClick,
    )
}
