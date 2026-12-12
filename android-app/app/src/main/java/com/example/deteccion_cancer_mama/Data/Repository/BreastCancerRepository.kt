package com.example.breast_cancer_ml.Data.Repository

import com.example.breast_cancer_ml.Data.ApiService.BreastCancerAPI
import com.example.breast_cancer_ml.Data.Models.PredictionResponse
import com.example.breast_cancer_ml.Data.Retrofit.RetrofitInstance
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class BreastCancerRepository (
    private val api: BreastCancerAPI = RetrofitInstance.api
) {
    suspend fun uploadImage(file: File): PredictionResponse {
        val multipart = prepareImage(file)
        return api.uploadImage(multipart)
    }

    private fun prepareImage(file: File): MultipartBody.Part {
        val reqFile = file.asRequestBody("image/*".toMediaTypeOrNull())
        return MultipartBody.Part.createFormData("file", file.name, reqFile)
    }
}