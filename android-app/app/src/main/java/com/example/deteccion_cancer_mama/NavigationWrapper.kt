package com.example.breast_cancer_ml

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.breast_cancer_ml.Constants.Routes
import com.example.breast_cancer_ml.Screens.InitialPanel.InitialPanel
import com.example.breast_cancer_ml.Screens.Splash.SplashScreen
import com.example.breast_cancer_ml.Screens.Splash.SplashViewModel

@Composable
fun NavigationWrapper(navHostController : NavHostController){
    val splashViewModel : SplashViewModel = viewModel()
    NavHost(navController = navHostController, startDestination = Routes.Splash){
        composable(Routes.Splash){
            SplashScreen(viewModel = splashViewModel, navHostController = navHostController)
        }
        composable(Routes.InitialPanel){
            InitialPanel()
        }
    }
}