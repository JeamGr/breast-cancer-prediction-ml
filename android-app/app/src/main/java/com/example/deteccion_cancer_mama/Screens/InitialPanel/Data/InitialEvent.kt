package com.example.breast_cancer_ml.Screens.InitialPanel.Data
import java.io.File
sealed class InitialEvent {
    data class OnImageSelected(val file: File) : InitialEvent()
}