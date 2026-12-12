package com.example.breast_cancer_ml.Data.Models

data class PredictionResponse(
    val prediction : String,
    val confidence : String,
    val processed_image_base64: String? = null
)