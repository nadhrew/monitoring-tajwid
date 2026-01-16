package com.tajwidmonitor.data.api

import com.tajwidmonitor.data.model.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Retrofit API Service for Mumtaz backend
 */
interface TajwidApiService {

    // ==================== AUTH ====================
    
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    

    @Multipart
    @POST("register")
    suspend fun register(
        @PartMap parts: Map<String, @JvmSuppressWildcards okhttp3.RequestBody>,
        @Part paymentProof: okhttp3.MultipartBody.Part? = null,
        @Part certificationDocument: okhttp3.MultipartBody.Part? = null
    ): Response<AuthResponse>
    
    @POST("auth/google")
    suspend fun googleLogin(@Body request: GoogleLoginRequest): Response<AuthResponse>
    
    @POST("logout")
    suspend fun logout(): Response<MessageResponse>
    
    @GET("user")
    suspend fun getUser(): Response<User>

    @POST("user/update")
    suspend fun updateProfile(@Body request: UpdateProfileRequest): Response<UpdateProfileResponse>
    
    @Multipart
    @POST("upload-certification")
    suspend fun uploadCertification(
        @Part document: okhttp3.MultipartBody.Part,
        @Part("details") details: okhttp3.RequestBody
    ): Response<MessageResponse>

    @Multipart
    @POST("user/avatar")
    suspend fun uploadAvatar(
        @Part avatar: okhttp3.MultipartBody.Part
    ): Response<AuthResponse>
    
    // ==================== MATERIALS ====================
    
    @GET("materials")
    suspend fun getMaterials(): Response<List<Material>>
    
    @GET("materials/{id}")
    suspend fun getMaterial(@Path("id") id: Long): Response<Material>
    
    // ==================== HALAQOH (TEACHER) ====================
    
    @GET("teacher/dashboard")
    suspend fun getTeacherDashboard(): Response<TeacherDashboardResponse>

    @GET("teacher/halaqohs")
    suspend fun getTeacherHalaqohs(): Response<List<Halaqoh>>
    
    @POST("halaqohs")
    suspend fun createHalaqoh(@Body request: CreateHalaqohRequest): Response<Halaqoh>
    
    @GET("halaqohs/{id}")
    suspend fun getHalaqoh(@Path("id") id: Long): Response<Halaqoh>

    @Multipart
    @POST("teacher/halaqohs/{id}/update")
    suspend fun updateHalaqoh(
        @Path("id") id: Long,
        @Part("name") name: okhttp3.RequestBody,
        @Part("description") description: okhttp3.RequestBody,
        @Part("schedule") schedule: okhttp3.RequestBody,
        @Part coverImage: okhttp3.MultipartBody.Part? = null
    ): Response<Halaqoh>
    
    @PUT("teacher/halaqohs/{id}/code")
    suspend fun refreshHalaqohCode(@Path("id") id: Long): Response<HalaqohRefreshResponse>
    
    @DELETE("teacher/halaqohs/{id}/students/{studentId}")
    suspend fun removeStudent(
        @Path("id") halaqohId: Long,
        @Path("studentId") studentId: Long
    ): Response<MessageResponse>
    
    @DELETE("teacher/halaqohs/{id}")
    suspend fun deleteHalaqoh(@Path("id") id: Long): Response<MessageResponse>
    
    @POST("halaqohs/{id}/tasks")
    suspend fun createTask(
        @Path("id") halaqohId: Long,
        @Body request: CreateTaskRequest
    ): Response<Task>
    
    @GET("teacher/submissions")
    suspend fun getTeacherSubmissions(
        @Query("status") status: String? = null
    ): Response<List<Submission>>

    @GET("tasks/{id}/submissions")
    suspend fun getTaskSubmissions(@Path("id") taskId: Long): Response<List<Submission>>
    
    @POST("submissions/{id}/grade")
    suspend fun gradeSubmission(
        @Path("id") submissionId: Long,
        @Body request: GradeSubmissionRequest
    ): Response<Submission>
    
    // ==================== HALAQOH (STUDENT) ====================
    
    @GET("student/halaqohs")
    suspend fun getStudentHalaqohs(): Response<List<Halaqoh>>
    
    @POST("halaqohs/join")
    suspend fun joinHalaqoh(@Body request: JoinHalaqohRequest): Response<Halaqoh>
    
    @GET("student/tasks")
    suspend fun getStudentTasks(): Response<List<Task>>
    
    @Multipart
    @POST("tasks/{id}/submit")
    suspend fun submitTask(
        @Path("id") taskId: Long,
        @Part audio: okhttp3.MultipartBody.Part,
        @Part("duration") duration: okhttp3.RequestBody, // Added duration
        @Part("notes") notes: okhttp3.RequestBody?
    ): Response<Submission>
    
    @GET("submissions/{id}")
    suspend fun getSubmission(@Path("id") id: Long): Response<Submission>

    @POST("halaqohs/{id}/leave")
    suspend fun leaveHalaqoh(@Path("id") id: Long): Response<MessageResponse>
    @GET("notifications")
    suspend fun getNotifications(): Response<List<NotificationModel>>
    
    // ==================== CHAT ====================
    
    @GET("halaqohs/{id}/messages")
    suspend fun getMessages(@Path("id") halaqohId: Long): Response<ApiResponse<List<Message>>>
    
    @POST("halaqohs/{id}/messages")
    suspend fun sendMessage(
        @Path("id") halaqohId: Long,
        @Body request: SendMessageRequest
    ): Response<ApiResponse<Message>>

    @DELETE("messages/{id}")
    suspend fun deleteMessage(
        @Path("id") messageId: Long,
        @Query("type") type: String
    ): Response<ApiResponse<Unit>>
}

/**
 * Simple message response
 */
@com.squareup.moshi.JsonClass(generateAdapter = true)
data class MessageResponse(
    @com.squareup.moshi.Json(name = "message") val message: String
)

/**
 * Material model
 */
@com.squareup.moshi.JsonClass(generateAdapter = true)
data class Material(
    @com.squareup.moshi.Json(name = "id") val id: Long,
    @com.squareup.moshi.Json(name = "title") val title: String,
    @com.squareup.moshi.Json(name = "description") val content: String?, // Mapped to content var
    @com.squareup.moshi.Json(name = "type") val type: String?, // video, article
    @com.squareup.moshi.Json(name = "category") val category: String?, // Added category
    @com.squareup.moshi.Json(name = "url") val mediaUrl: String? = null // Mapped to mediaUrl var
)

/**
 * Dashboard Response
 */
@com.squareup.moshi.JsonClass(generateAdapter = true)
data class TeacherDashboardResponse(
    @com.squareup.moshi.Json(name = "success") val success: Boolean,
    @com.squareup.moshi.Json(name = "data") val data: DashboardData
)

@com.squareup.moshi.JsonClass(generateAdapter = true)
data class DashboardData(
    @com.squareup.moshi.Json(name = "stats") val stats: DashboardStats,
    @com.squareup.moshi.Json(name = "recent_submissions") val recentSubmissions: List<Submission>,
    @com.squareup.moshi.Json(name = "active_halaqohs") val activeHalaqohs: List<Halaqoh>? = null
)

@com.squareup.moshi.JsonClass(generateAdapter = true)
data class DashboardStats(
    @com.squareup.moshi.Json(name = "total_halaqoh") val totalHalaqoh: Int,
    @com.squareup.moshi.Json(name = "total_santri") val totalSantri: Int
)
