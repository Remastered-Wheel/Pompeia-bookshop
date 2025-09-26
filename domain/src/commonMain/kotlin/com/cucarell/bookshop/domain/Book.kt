package com.cucarell.bookshop.domain

typealias ISBN = String

data class Book(
    val isbn: ISBN,
    val title: String,
    val authors: List<String>,
)
