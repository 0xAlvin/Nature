package com.example.nature.data

import android.content.Context
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.example.nature.data.local.AmphibianDatabase
import com.example.nature.data.repo.AmphibianRepository
import com.example.nature.data.repo.NetworkAmphibianRepository
import com.example.nature.data.network.AmphibiansApiService
import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import kotlin.getValue

interface AppContainer {
    val amphibiansRepository: AmphibianRepository
    val amphibianDao: com.example.nature.data.local.AmphibianDao
    val imageLoader: ImageLoader
}

class DefaultAppContainer(private val context: Context) : AppContainer {
    private val baseUrl = "https://android-kotlin-fun-mars-server.appspot.com/"

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: AmphibiansApiService by lazy{
        retrofit.create(AmphibiansApiService::class.java)
    }

    override val amphibiansRepository: AmphibianRepository by lazy {
        NetworkAmphibianRepository(retrofitService)
    }

    override val amphibianDao: com.example.nature.data.local.AmphibianDao by lazy {
        AmphibianDatabase.getDatabase(context).amphibianDao()
    }

    override val imageLoader: ImageLoader by lazy {
        ImageLoader.Builder(context)
            .memoryCache {
                MemoryCache.Builder(context)
                    .maxSizePercent(0.25)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(context.cacheDir.resolve("image_cache"))
                    .maxSizePercent(0.02)
                    .build()
            }
            .build()
    }
}