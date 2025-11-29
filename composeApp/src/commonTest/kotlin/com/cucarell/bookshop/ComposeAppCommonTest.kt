package com.cucarell.bookshop

import com.cucarell.bookshop.di.modules
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.test.verify.verify
import kotlin.test.Test

class ComposeAppCommonTest {
    @OptIn(KoinExperimentalAPI::class)
    @Test
    fun koinTest() {
        modules.verify()
    }
}
