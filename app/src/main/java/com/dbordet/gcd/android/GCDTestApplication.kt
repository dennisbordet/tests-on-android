package com.dbordet.gcd.android

import android.app.Application
import com.dbordet.gcd.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.logger.Level

class GCDTestApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@GCDTestApplication)
            modules(listOf(appModule))
        }
    }
}
