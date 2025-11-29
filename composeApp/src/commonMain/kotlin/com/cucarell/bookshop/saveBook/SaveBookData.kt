package com.cucarell.bookshop.saveBook

import com.cucarell.bookshop.domain.Book
import com.cucarell.bookshop.saveBook.state.SaveBookHolderState

data class SaveBookData(
    val isbn: String,
    val title: String,
    val authors: List<String>,
) {
    fun toBook(): Book = Book(
        isbn = isbn,
        title = title,
        authors = authors,
    )
}

fun SaveBookHolderState.toSaveBookData(authors: List<String>): SaveBookData = SaveBookData(
    isbn = isbn.text.toString(),
    title = title.text.toString(),
    authors = authors,
)
