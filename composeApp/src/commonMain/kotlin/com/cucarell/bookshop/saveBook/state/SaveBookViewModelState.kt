package com.cucarell.bookshop.saveBook.state

data class SaveBookViewModelState(
    val isSaving: Boolean = false,
    val error: String? = null,
    val authors: List<String> = emptyList(),
)
