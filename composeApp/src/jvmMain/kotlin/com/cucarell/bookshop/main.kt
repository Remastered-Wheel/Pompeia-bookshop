package com.cucarell.bookshop

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.cucarell.bookshop.di.initKoin

fun main() = application {
    initKoin()
    Window(
        onCloseRequest = ::exitApplication,
        title = "Bookshop",
    ) {
        App()
    }
}