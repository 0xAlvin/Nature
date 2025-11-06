package com.example.nature.data.network

import com.example.nature.data.model.Amphibian
import retrofit2.http.GET


interface AmphibiansApiService{
        @GET("amphibians")
        suspend fun getAmphibians() : List<Amphibian>
}
