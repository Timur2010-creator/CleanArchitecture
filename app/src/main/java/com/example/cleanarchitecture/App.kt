package com.example.cleanarchitecture

import android.app.Application
import com.example.cleanarchitecture.di.dataModule
import com.example.cleanarchitecture.di.domainModule
import com.example.cleanarchitecture.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.logger.Level

class App: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            androidLogger(Level.DEBUG)
            modules(
                dataModule,
                domainModule,
                presentationModule
            )
        }
    }
}