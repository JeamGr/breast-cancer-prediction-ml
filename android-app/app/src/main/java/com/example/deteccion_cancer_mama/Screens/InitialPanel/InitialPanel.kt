package com.example.breast_cancer_ml.Screens.InitialPanel

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.util.Base64
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.breast_cancer_ml.Screens.InitialPanel.Data.InitialEvent
import com.example.breast_cancer_ml.Screens.InitialPanel.Data.InitialUiState
import com.example.breast_cancer_ml.URI.bitmapToFile.bitmapToFile
import com.example.breast_cancer_ml.URI.uriToFile.uriToFile

@Composable
fun InitialPanel(){
    Content()
}

@Composable
fun Content(
    viewModel: InitialPanelViewModel = viewModel()
){
    val context = LocalContext.current
    val uiState = viewModel.uiState.collectAsState()

    val cameraPermission = Manifest.permission.CAMERA

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let {
            val file = bitmapToFile(context, it)
            viewModel.onEvent(InitialEvent.OnImageSelected(file))
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            // Si el usuario aceptó → abrir cámara
            cameraLauncher.launch()
        } else {
            Toast.makeText(context, "Se necesita permiso de cámara", Toast.LENGTH_SHORT).show()
        }
    }
    // Launchers
    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            val file = uriToFile(context, it)
            viewModel.onEvent(InitialEvent.OnImageSelected(file))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ImagePickerButtons(
            onGalleryClick = { galleryLauncher.launch("image/*") },
            onCameraClick = {
                val granted = ContextCompat.checkSelfPermission(context, cameraPermission) == PackageManager.PERMISSION_GRANTED
                if (granted) {
                    cameraLauncher.launch()
                } else {
                    permissionLauncher.launch(cameraPermission)
                }}
        )

        Spacer(Modifier.height(20.dp))

        //Muestra resultados, loading o error
        PredictionResult(uiState.value)
    }
}


@Composable
fun ImagePickerButtons(
    onGalleryClick: () -> Unit,
    onCameraClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Button(
            onClick = onGalleryClick,
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC8D8),
                contentColor = Color.Black
            )) {
            Text("Seleccionar Galeria")
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onCameraClick,
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC8D8),
                contentColor = Color.Black
            )){
            Text("Seleccionar Camara")
        }
    }
}

@Composable
fun PredictionResult(ui: InitialUiState) {

    when {
        ui.isLoading -> {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(8.dp))
            Text("Analizando imagen...", style = MaterialTheme.typography.bodySmall)
        }

        ui.errorMessage != null -> {
            Text(
                text = "Error: ${ui.errorMessage}",
                color = Color.Red,
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        ui.prediction != null && ui.confidence != null -> {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Predicción: ${ui.prediction}",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (ui.prediction == "Maligno") Color.Red else Color(0xFF4CAF50)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Confianza: ${ui.confidence}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    ui.processedImageBase64?.let { base64String ->
                        Spacer(modifier = Modifier.height(11.dp))
                        Text("Imagen Procesada:", style = MaterialTheme.typography.labelMedium)
                        Base64Image(base64Str = base64String)
                    }
                }
            }
        }
    }
}

@Composable
fun Base64Image(base64Str: String) {
    val pureBase64 = base64Str.substringAfter(",")

    val bitmap = remember(pureBase64) {
        try {
            val decodedBytes = Base64.decode(pureBase64, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
        } catch (e: Exception) {
            null
        }
    }

    bitmap?.let { bt ->
        Image(
            bitmap = bt.asImageBitmap(),
            contentDescription = "Imagen procesada",
            modifier = Modifier
                .size(250.dp)
                .padding(8.dp)
        )
    }
}


