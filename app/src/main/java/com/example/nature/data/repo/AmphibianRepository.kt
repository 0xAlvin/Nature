package com.example.nature.data.repo

import android.util.Log
import com.example.nature.data.model.Amphibian
import com.example.nature.data.network.AmphibiansApiService

interface AmphibianRepository{
    suspend fun getAmphibians() : List<Amphibian>
}

class NetworkAmphibianRepository(
    private val amphibianApiService: AmphibiansApiService
) : AmphibianRepository {
    override suspend fun getAmphibians(): List<Amphibian> {
        return try {
            Log.d("Repository", "Making API call...")
            val result = amphibianApiService.getAmphibians()
            Log.d("Repository", "API call successful: ${result.size} items")
            result
        } catch (e: Exception) {
            Log.e("Repository", "API call failed", e)
            throw e
        }
    }
}