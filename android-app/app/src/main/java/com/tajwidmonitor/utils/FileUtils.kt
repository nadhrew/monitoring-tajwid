package com.tajwidmonitor.utils

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

object FileUtils {
    fun getFileFromUri(context: Context, uri: Uri): File? {
        try {
            val inputStream: InputStream? = context.contentResolver.openInputStream(uri)
            if (inputStream != null) {
                // Create a temporary file
                val tempFile = File.createTempFile("upload", ".jpg", context.cacheDir)
                val outputStream = FileOutputStream(tempFile)
                
                inputStream.copyTo(outputStream)
                
                inputStream.close()
                outputStream.close()
                
                return tempFile
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }
}
