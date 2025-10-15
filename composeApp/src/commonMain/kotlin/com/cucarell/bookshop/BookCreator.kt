package com.cucarell.bookshop


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.repository.application.BookService
import com.cucarell.bookshop.repository.infrastructure.inMemory.BookRepositoryInMemory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun BookCreator(
    bookService: BookService,
    bookList: MutableList<Book>,
    navController: NavHostController,
    scope: CoroutineScope,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        var isbn: String by remember { mutableStateOf("") }
        var title: String by remember { mutableStateOf("") }
        val authors: MutableList<String> = remember { mutableStateListOf() }

        TextField(
            value = isbn,
            onValueChange = { isbn = it },
            label = { Text("ISBN") }
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Títol") }
        )

        AuthorList(authors)
        NewAuthor(authors)

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround

        ) {
            Button(
                onClick = { navController.navigateUp() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Cancelar")
            }
            Button(
                onClick = {
                    val book = Book(
                        isbn = isbn,
                        title = title,
                        authors = authors,
                    )

                    scope.launch {
                        bookService.saveBook(book)
                        refreshList(bookService, bookList)
                    }

                    navController.navigateUp()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
            ) {
                Text("Afegir llibre")
            }
        }
    }
}

@Composable
fun AuthorList(authors: List<String>, modifier: Modifier = Modifier) {
    if (authors.isEmpty()) {
        Text("No s'ha afegit cap autor.")
    } else {
        Column(modifier = modifier) {
            authors.forEach { Text(it) }
        }
    }
}

@Composable
fun NewAuthor(authors: MutableList<String>, modifier: Modifier = Modifier) {
    var author: String by remember { mutableStateOf("") }

    Row(modifier = modifier) {
        TextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Nou actor") }
        )
        Button(
            enabled = author.isNotBlank(),
            onClick = {
                authors.add(author)
                author = ""
            }) {
            Text("Afegir autor")
        }
    }

}

@Preview
@Composable
fun BookCreatorPreview() {
    val bookService = BookService(BookRepositoryInMemory())
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()

    BookCreator(
        bookService = bookService,
        bookList = mutableListOf(),
        navController = navController,
        scope = scope,
    )
}
