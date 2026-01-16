package com.tajwidmonitor.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * User model representing both Guru and Santri
 */
@JsonClass(generateAdapter = true)
data class User(
    @Json(name = "id") val id: Long,
    @Json(name = "name") val name: String,
    @Json(name = "username") val username: String,
    @Json(name = "phone") val phone: String? = null,
    @Json(name = "role") val role: UserRole,
    @Json(name = "status") val status: UserStatus,
    @Json(name = "avatar_url") val profilePhoto: String? = null,
    @Json(name = "created_at") val createdAt: String? = null,
    @Json(name = "is_online") val isOnline: Boolean = false
)

enum class UserRole {
    @Json(name = "admin") ADMIN,
    @Json(name = "guru") GURU,
    @Json(name = "santri") SANTRI
}

enum class UserStatus {
    @Json(name = "pending") PENDING,
    @Json(name = "active") ACTIVE,
    @Json(name = "rejected") REJECTED
}

/**
 * Login request body
 */
@JsonClass(generateAdapter = true)
data class LoginRequest(
    @Json(name = "username") val username: String,
    @Json(name = "password") val password: String,
    @Json(name = "role") val role: String
)

/**
 * Register request body
 */
@JsonClass(generateAdapter = true)
data class RegisterRequest(
    @Json(name = "name") val name: String,
    @Json(name = "username") val username: String,
    @Json(name = "password") val password: String,
    @Json(name = "password_confirmation") val passwordConfirmation: String,
    @Json(name = "role") val role: String,
    @Json(name = "phone") val phone: String? = null
)

/**
 * Auth response from API
 */
@JsonClass(generateAdapter = true)
data class AuthResponse(
    @Json(name = "user") val user: User,
    @Json(name = "access_token") val token: String? = null,
    @Json(name = "message") val message: String? = null
)

/**
 * Update Profile Request
 */
@JsonClass(generateAdapter = true)
data class UpdateProfileRequest(
    @Json(name = "name") val name: String,
    @Json(name = "username") val username: String? = null,
    @Json(name = "password") val password: String? = null,
)

/**
 * Update Profile Response
 */
@JsonClass(generateAdapter = true)
data class UpdateProfileResponse(
    @Json(name = "message") val message: String,
    @Json(name = "user") val user: User
)

/**
 * Generic API response wrapper
 */
@JsonClass(generateAdapter = true)
data class ApiResponse<T>(
    @Json(name = "success") val success: Boolean,
    @Json(name = "data") val data: T? = null,
    @Json(name = "message") val message: String? = null,
    @Json(name = "errors") val errors: Map<String, List<String>>? = null
)
