package com.tajwidmonitor.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Message(
    @Json(name = "id") val id: Long,
    @Json(name = "halaqoh_id") val halaqohId: Long,
    @Json(name = "user_id") val userId: Long,
    @Json(name = "content") val content: String,
    @Json(name = "created_at") val createdAt: String,
    @Json(name = "user") val user: ChatUser? // Sender details
)

@JsonClass(generateAdapter = true)
data class ChatUser(
    @Json(name = "id") val id: Long,
    @Json(name = "name") val name: String,
    @Json(name = "avatar") val avatar: String?
)

@JsonClass(generateAdapter = true)
data class SendMessageRequest(
    @Json(name = "content") val content: String
)



// Placeholder if needed, or I should remove the line from ApiService
@JsonClass(generateAdapter = true)
data class NotificationModel(
    @Json(name = "id") val id: Long,
    @Json(name = "title") val title: String,
    @Json(name = "message") val message: String
)
