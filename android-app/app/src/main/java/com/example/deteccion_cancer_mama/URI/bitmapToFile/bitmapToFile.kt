package com.example.breast_cancer_ml.URI.bitmapToFile

import android.content.Context
import android.graphics.Bitmap
import java.io.File
import java.io.FileOutputStream

fun bitmapToFile(context: Context, bitmap: Bitmap): File {
    // Crear archivo temporal en cache
    val file = File(
        context.cacheDir,
        "captured_image_${System.currentTimeMillis()}.jpg"
    )

    FileOutputStream(file).use { out ->
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
        out.flush()
    }

    return file
}