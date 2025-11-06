package com.example.nature.data.di

import android.content.Context
import com.example.nature.data.local.AmphibianDao
import com.example.nature.data.local.AppDatabase
import com.example.nature.data.network.AmphibiansApiService
import com.example.nature.data.repo.AmphibianRepository
import com.example.nature.data.repo.NetworkAmphibianRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import kotlin.getValue


class DefaultAppContainer(private val context: Context) : AppContainerInterface {
    private val baseUrl = "https://android-kotlin-fun-mars-server.appspot.com/"

    val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY // Shows full request/response
    }

    val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .client(okHttpClient)
        .baseUrl(baseUrl)
        .build()
    private val retrofitService : AmphibiansApiService by lazy {
        retrofit.create(AmphibiansApiService::class.java)
    }
    override val amphibiansRepository: AmphibianRepository by lazy {
        NetworkAmphibianRepository(retrofitService)
    }

    override val amphibianDao: AmphibianDao by lazy {
        AppDatabase.getDatabase(context).amphibianDao()
    }
}