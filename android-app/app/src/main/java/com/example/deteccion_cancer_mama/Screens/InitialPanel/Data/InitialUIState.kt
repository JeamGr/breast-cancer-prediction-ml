package com.example.breast_cancer_ml.Screens.InitialPanel.Data

data class InitialUiState(
    val isLoading: Boolean = false,
    val prediction: String? = null,
    val confidence: String? = null,
    val processedImageBase64: String? = null,
    val errorMessage: String? = null
)