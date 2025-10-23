package com.cucarell.bookshop

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    object BookList

    @Serializable
    object SaveBook
}
