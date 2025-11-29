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
import com.cucarell.bookshop.bookList.presentation.BookListStateHolder
import com.cucarell.bookshop.saveBook.presentation.SaveBookStateHolder
import com.cucarell.bookshop.saveBook.saveBookAuthor.presentation.SaveBookAuthorStateHolder
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

private const val NEW_AUTHOR = "new_author"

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
        composable<Route.SaveBook> {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val newAuthor: String? = navBackStackEntry?.savedStateHandle?.remove<String>(NEW_AUTHOR)

            SaveBookSetup(
                onReturnClick = navController::navigateUp,
                onSaveAuthor = { navController.navigate(route = Route.SaveBookAuthor) },
                newAuthor = newAuthor,
            )
        }
        composable<Route.SaveBookAuthor> {
            val onSaveAuthor = { name: String ->
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.set(NEW_AUTHOR, name)
                navController.navigateUp()
            }

            SaveBookAuthorSetup(
                onReturnClick = navController::navigateUp,
                onSaveAuthor = onSaveAuthor
            )
        }
    }
}

@Composable
private fun BookListSetup(onSaveBookClick: () -> Unit) = BookListStateHolder(
    viewModel = koinViewModel(),
    onSaveBookClick = onSaveBookClick,
)

@Composable
private fun SaveBookSetup(onReturnClick: () -> Unit, onSaveAuthor: () -> Unit, newAuthor: String?) =
    SaveBookStateHolder(
        viewModel = koinViewModel(),
        onReturnClick = onReturnClick,
        onSaveAuthor = onSaveAuthor,
        newAuthor = newAuthor,
    )

@Composable
private fun SaveBookAuthorSetup(onReturnClick: () -> Unit, onSaveAuthor: (String) -> Boolean) =
    SaveBookAuthorStateHolder(
        viewModel = koinViewModel(),
        onReturnClick = onReturnClick,
        onSaveAuthor = onSaveAuthor,
    )
