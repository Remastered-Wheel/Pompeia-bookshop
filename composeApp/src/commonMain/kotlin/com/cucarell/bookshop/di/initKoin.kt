package com.cucarell.bookshop.di

import co.touchlab.kermit.Logger
import co.touchlab.kermit.koin.KermitKoinLogger
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        logger(logger = KermitKoinLogger(Logger.withTag("koin")))

        config?.invoke(this)
        modules(modules)
    }
}
