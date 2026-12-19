package com.example.sporthub

import android.app.Application
import com.example.sporthub.di.networkModule
import com.example.sporthub.di.appModule
import com.example.sporthub.di.firebaseModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class SportHubApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@SportHubApplication)
            modules(networkModule, appModule, firebaseModule)
        }
    }
}