package com.example.breast_cancer_ml.Screens.Splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.breast_cancer_ml.Constants.Routes
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {
    private val _isVisible = MutableStateFlow(false)
    val isVisible: StateFlow<Boolean> = _isVisible

    private val _navigationTarget = MutableStateFlow<String?>(null)
    val navigationTarget: StateFlow<String?> = _navigationTarget

    init {
        viewModelScope.launch {
            _isVisible.value = true
            delay(4000) // Tiempo del splash

            // Navegación directa sin validación
            _navigationTarget.value = Routes.InitialPanel
        }
    }
}