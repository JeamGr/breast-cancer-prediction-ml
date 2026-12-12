package com.example.breast_cancer_ml.Data.ApiService

import com.example.breast_cancer_ml.Data.Models.PredictionResponse
import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface BreastCancerAPI{
    @Multipart
    @POST("/predict") // <-- Cámbialo si tu endpoint tiene otro nombre
    suspend fun uploadImage(
        @Part file: MultipartBody.Part
    ): PredictionResponse
}