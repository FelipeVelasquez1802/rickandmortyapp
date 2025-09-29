package com.test.rickandmortyapp.presentation

import android.app.Application
import com.test.rickandmortyapp.presentation.common.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.logger.Level

class RickAndMortyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@RickAndMortyApplication)
        }
    }
}