package com.example.nature.ui.screens

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.nature.AmphibianApplication
import com.example.nature.data.local.AmphibianDao
import com.example.nature.data.model.Amphibian
import com.example.nature.data.repo.AmphibianRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface AppUiState {
    object Loading : AppUiState
    data class Error(val message: String) : AppUiState
    data class Success(val amphibianData: List<Amphibian>, val isRefreshing: Boolean = false) : AppUiState
}

class AmphibianViewModel(
    private val amphibiansRepository : AmphibianRepository,
    private val amphibianDao: AmphibianDao
) : ViewModel() {
    private val _uiState = MutableStateFlow<AppUiState>(AppUiState.Loading)
    val uiState : StateFlow<AppUiState> = _uiState.asStateFlow()

    init {
        getAmphibians()
        Log.d("viewmodel", "created")
    }

    fun getAmphibians(isRefreshing: Boolean = false){
        viewModelScope.launch {
            if (!isRefreshing) {
                _uiState.value = AppUiState.Loading
            } else {
                _uiState.update { (it as? AppUiState.Success)?.copy(isRefreshing = true) ?: it }
            }
            
            val result = try {
                val remoteAmphibians = amphibiansRepository.getAmphibians()
                val localAmphibians = amphibianDao.getAllAmphibians().first()

                val combinedAmphibians = remoteAmphibians.map { remoteAmphibian ->
                    val localAmphibian = localAmphibians.find { it.name == remoteAmphibian.name }
                    remoteAmphibian.copy(isFavorite = localAmphibian?.isFavorite ?: false)
                }
                Log.d("Coroutine scope", "executed")
                AppUiState.Success(combinedAmphibians)
            } catch (e: Exception) {
                Log.e("Repository", "API call failed", e)
                when (e) {
                    is IOException -> AppUiState.Error("Network Error. Please check your internet connection.")
                    is HttpException -> AppUiState.Error("Service unavailable. Please try again later.")
                    else -> AppUiState.Error("An unknown error occurred.")
                }
            }
            _uiState.value = result
        }
    }

    fun toggleFavorite(amphibian: Amphibian) {
        viewModelScope.launch {
            val isCurrentlyFavorite = amphibian.isFavorite
            val updatedAmphibian = amphibian.copy(isFavorite = !isCurrentlyFavorite)

            if (updatedAmphibian.isFavorite) {
                amphibianDao.insert(updatedAmphibian)
            } else {
                amphibianDao.delete(updatedAmphibian)
            }

            _uiState.update { currentState ->
                if (currentState is AppUiState.Success) {
                    val updatedList = currentState.amphibianData.map { amph ->
                        if (amph.name == updatedAmphibian.name) updatedAmphibian else amph
                    }
                    currentState.copy(amphibianData = updatedList)
                } else currentState
            }
        }
    }

    companion object {
        val Factory : ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as AmphibianApplication)
                val amphibianRepository = application.container.amphibiansRepository
                val amphibianDao = application.container.amphibianDao
                AmphibianViewModel(amphibiansRepository = amphibianRepository, amphibianDao = amphibianDao)
            }
        }
    }
}