package com.cucarell.bookshop

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform