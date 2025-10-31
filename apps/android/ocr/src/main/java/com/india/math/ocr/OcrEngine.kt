package com.india.math.ocr

import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

class OcrEngine {
    private val client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    fun analyze(image: ImageProxy, onResult: (String) -> Unit, onError: (Throwable) -> Unit = {}) {
        val mediaImage = image.image ?: return image.close()
        val input = InputImage.fromMediaImage(mediaImage, image.imageInfo.rotationDegrees)
        client.process(input)
            .addOnSuccessListener { onResult(it.text) }
            .addOnFailureListener { onError(it) }
            .addOnCompleteListener { image.close() }
    }
}


