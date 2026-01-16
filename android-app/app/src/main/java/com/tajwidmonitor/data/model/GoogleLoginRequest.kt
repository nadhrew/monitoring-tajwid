package com.tajwidmonitor.data.model

data class GoogleLoginRequest(
    val google_id: String,
    val name: String,
    val photo_url: String? = null,
    val id_token: String? = null // Optional if verifying on backend
)
