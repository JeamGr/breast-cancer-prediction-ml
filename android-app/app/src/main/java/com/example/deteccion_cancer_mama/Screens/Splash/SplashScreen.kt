package com.example.breast_cancer_ml.Screens.Splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import com.example.deteccion_cancer_mama.R

@Composable
fun SplashScreen(viewModel : SplashViewModel, navHostController: NavHostController){
    val visible by viewModel.isVisible.collectAsState()
    val navigationTarget by viewModel.navigationTarget.collectAsState()

    LaunchedEffect(navigationTarget) {
        navigationTarget?.let {
            navHostController.navigate(it) {
                popUpTo("Splash") { inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFFFF)),
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(animationSpec = tween(durationMillis = 2000)),
            exit = fadeOut()
        ) {
            Splash(Modifier.fillMaxSize())
        }
    }
}

@Composable
fun Splash(modifier : Modifier){
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        LogoBreast(Modifier.fillMaxWidth())
    }
}

@Composable
fun LogoBreast(modifier : Modifier){
    Image(painter = painterResource(id = R.drawable.logo_breast_cancer),
        contentDescription = "Logo Cancer de Mama",
        modifier = modifier)
}