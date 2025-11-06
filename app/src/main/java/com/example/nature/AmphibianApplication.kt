package com.example.nature

import android.app.Application
import coil.ImageLoader
import com.example.nature.data.AppContainer
import com.example.nature.data.DefaultAppContainer

class AmphibianApplication : Application() {
    lateinit var container: AppContainer
    lateinit var imageLoader: ImageLoader
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
        imageLoader = container.imageLoader
    }
}
