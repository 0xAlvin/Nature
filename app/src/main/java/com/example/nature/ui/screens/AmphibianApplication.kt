package com.example.nature.ui.screens

import android.app.Application
import com.example.nature.data.di.AppContainerInterface
import com.example.nature.data.di.DefaultAppContainer

class AmphibianApplication : Application() {
    lateinit var container: AppContainerInterface
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}
