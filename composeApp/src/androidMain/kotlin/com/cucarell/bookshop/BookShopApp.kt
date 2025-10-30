package com.cucarell.bookshop

import android.app.Application
import com.cucarell.bookshop.di.initKoin
import org.koin.android.ext.koin.androidContext

class BookShopApp : Application() {
    override fun onCreate() {
        super.onCreate()

        initKoin {
            androidContext(this@BookShopApp)
        }
    }
}
