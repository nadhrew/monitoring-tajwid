package com.tajwidmonitor.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Halaqoh (Class/Group) model
 */
@JsonClass(generateAdapter = true)
data class Halaqoh(
    @Json(name = "id") val id: Long,
    @Json(name = "teacher_id") val teacherId: Long,
    @Json(name = "name") val name: String,
    @Json(name = "access_code") val code: String,
    @Json(name = "description") val description: String? = null,
    @Json(name = "schedule") val schedule: String? = null,
    @Json(name = "cover_image") val coverImage: String? = null,
    @Json(name = "is_active") val isActive: Boolean = true,
    @Json(name = "created_at") val createdAt: String? = null,
    
    // Nested relations (optional, may be null depending on API response)
    @Json(name = "teacher") val guru: User? = null,
    @Json(name = "members") val members: List<HalaqohMember>? = null,
    @Json(name = "students_count") val studentsCount: Int? = null,
    
    // Stats from show endpoint
    @Json(name = "stats") val stats: HalaqohStats? = null
)

/**
 * Response for refreshing halaqoh code
 */
@JsonClass(generateAdapter = true)
data class HalaqohRefreshResponse(
    @Json(name = "message") val message: String,
    @Json(name = "access_code") val code: String
)

/**
 * Halaqoh member (Santri in a Halaqoh)
 */
@JsonClass(generateAdapter = true)
data class HalaqohMember(
    @Json(name = "id") val id: Long,
    @Json(name = "halaqoh_id") val halaqohId: Long,
    @Json(name = "santri_id") val santriId: Long,
    @Json(name = "joined_at") val joinedAt: String,
    
    // Nested santri user data
    @Json(name = "santri") val santri: User? = null
)

/**
 * Request to create a new Halaqoh
 */
@JsonClass(generateAdapter = true)
data class CreateHalaqohRequest(
    @Json(name = "name") val name: String,
    @Json(name = "description") val description: String? = null,
    @Json(name = "schedule") val schedule: String? = null
)

/**
 * Request to join a Halaqoh with code
 */
@JsonClass(generateAdapter = true)
data class JoinHalaqohRequest(
    @Json(name = "code") val code: String
)

/**
 * Halaqoh statistics for guru dashboard
 */
@JsonClass(generateAdapter = true)
data class HalaqohStats(
    @Json(name = "total_setoran") val totalSetoran: Int,
    @Json(name = "average_score") val averageScore: Double,
    @Json(name = "active_santri") val activeSantri: Int
)
