package com.india.math

import android.content.Context
import android.content.Intent

fun shareToWhatsApp(context: Context, body: String) {
    val sendIntent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, "For learning • $body")
        type = "text/plain"
        `package` = "com.whatsapp"
    }
    context.startActivity(Intent.createChooser(sendIntent, "Share"))
}


