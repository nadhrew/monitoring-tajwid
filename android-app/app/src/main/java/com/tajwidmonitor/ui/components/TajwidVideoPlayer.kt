package com.tajwidmonitor.ui.components

import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import java.util.regex.Pattern

@Composable
fun TajwidVideoPlayer(
    videoUrl: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    
    val videoId = remember(videoUrl) { extractYoutubeId(videoUrl) }
    
    // If we can't extract ID, maybe fallback to loading the URL directly or existing logic
    // For now we assume youtube links as per request
    
    val embedUrl = if (videoId != null) {
        "https://www.youtube.com/embed/$videoId?playsinline=1"
    } else {
        videoUrl // Fallback
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f/9f)
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        if (videoId != null || videoUrl.isNotEmpty()) {
            AndroidView(
                factory = { ctx ->
                    WebView(ctx).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.loadWithOverviewMode = true
                        settings.useWideViewPort = true
                        
                        webChromeClient = WebChromeClient()
                        webViewClient = WebViewClient()
                        
                        loadUrl(embedUrl)
                    }
                },
                update = { webView ->
                    // webView.loadUrl(embedUrl) // Avoid reloading on every recomposition unless url changes
                },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text("Invalid Video URL", color = Color.White)
        }
    }
}

private fun extractYoutubeId(url: String): String? {
    val pattern = "(?<=watch\\?v=|/videos/|embed\\/|youtu.be\\/|\\/v\\/|\\/e\\/|watch\\?v%3D|watch\\?feature=player_embedded&v=|%2Fvideos%2F|embed%\u200C\u200B2F|youtu.be%2F|%2Fv%2F)[^#\\&\\?\\n]*"
    val compiledPattern = Pattern.compile(pattern)
    val matcher = compiledPattern.matcher(url)
    return if (matcher.find()) {
        matcher.group()
    } else {
        null
    }
}
