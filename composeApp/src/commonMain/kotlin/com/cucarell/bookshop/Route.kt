package com.cucarell.bookshop

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    object BookList : Route

    @Serializable
    object SaveBook : Route

    @Serializable
    object SaveBookAuthor : Route
}
