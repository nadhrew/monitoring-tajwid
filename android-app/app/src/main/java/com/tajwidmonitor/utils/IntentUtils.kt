package com.tajwidmonitor.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object IntentUtils {
    fun openWhatsApp(context: Context, phoneNumber: String) {
        try {
            // Format phone number: remove non-digits, replace leading 0 with 62
            var formattedNumber = phoneNumber.replace(Regex("[^0-9]"), "")
            if (formattedNumber.startsWith("0")) {
                formattedNumber = "62" + formattedNumber.substring(1)
            }
            
            // If number doesn't start with 62 (Indonesia), assuming it needs country code
            // This is a naive assumption, but works for most local cases. 
            // Better to have country code validation in input.
            
            val url = "https://wa.me/$formattedNumber"
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "WhatsApp not installed or error opening", Toast.LENGTH_SHORT).show()
        }
    }
}
