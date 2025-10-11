package com.cucarell.bookshop

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.cucarell.bookshop.repository.application.BookService

@Composable
fun NewBook(
    bookService: BookService,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    Text("We want to add a new book!")
}
