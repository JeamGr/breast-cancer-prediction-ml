package com.example.breast_cancer_ml.Screens.InitialPanel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.breast_cancer_ml.Data.Repository.BreastCancerRepository
import com.example.breast_cancer_ml.Screens.InitialPanel.Data.InitialEvent
import com.example.breast_cancer_ml.Screens.InitialPanel.Data.InitialUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File

class InitialPanelViewModel(private val repository: BreastCancerRepository = BreastCancerRepository()): ViewModel(){
    private val _uiState = MutableStateFlow(InitialUiState())
    val uiState : StateFlow<InitialUiState> = _uiState

    fun onEvent(event : InitialEvent){
        when (event){
            is InitialEvent.OnImageSelected ->{
                uploadImage(event.file)
            }
        }
    }

    private fun uploadImage(file: File){
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(
                    isLoading = true,
                    errorMessage = null,
                    prediction = null,
                    confidence = null
                )

                val response = repository.uploadImage(file)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    prediction = response.prediction,
                    confidence = response.confidence,
                    processedImageBase64 = response.processed_image_base64,
                    errorMessage = null
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Error"
                )
            }
        }
    }
}