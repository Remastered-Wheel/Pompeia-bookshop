package com.cucarell.bookshop

import com.cucarell.bookshop.di.modules
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.test.verify.verify
import kotlin.test.Test
import kotlin.test.assertEquals

class ComposeAppCommonTest {

    @Test
    fun example() {
        assertEquals(3, 1 + 2)
    }

    @OptIn(KoinExperimentalAPI::class)
    @Test
    fun koinTest() {
        modules.verify()
    }
}
