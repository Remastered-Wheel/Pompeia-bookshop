package com.cucarell.bookshop.saveBook.saveBookAuthor

data class SaveBookAuthorState(
    val authorInput: String = "",
    val suggestedAuthors: List<String> = emptyList(),
    val error: String? = null,
)
