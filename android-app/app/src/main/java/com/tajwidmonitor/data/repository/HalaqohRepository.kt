package com.tajwidmonitor.data.repository

import com.tajwidmonitor.data.api.TajwidApiService
import com.tajwidmonitor.data.model.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for Halaqoh (class/group) operations
 */
@Singleton
class HalaqohRepository @Inject constructor(
    private val apiService: TajwidApiService
) {
    /**
     * Get all halaqohs for teacher
     */
    suspend fun getTeacherHalaqohs(): Result<List<Halaqoh>> {
        return try {
            val response = apiService.getTeacherHalaqohs()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get halaqohs"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Get all halaqohs for student
     */
    suspend fun getStudentHalaqohs(): Result<List<Halaqoh>> {
        return try {
            val response = apiService.getStudentHalaqohs()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get halaqohs"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Create a new halaqoh (teacher only)
     */
    suspend fun createHalaqoh(
        name: String,
        description: String? = null,
        schedule: String? = null
    ): Result<Halaqoh> {
        return try {
            val request = CreateHalaqohRequest(name, description, schedule)
            val response = apiService.createHalaqoh(request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to create halaqoh"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Update halaqoh (teacher only)
     */
    suspend fun updateHalaqoh(
        id: Long,
        name: String,
        description: String,
        schedule: String,
        coverImageFile: java.io.File? = null
    ): Result<Halaqoh> {
        return try {
            val namePart = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), name)
            val descPart = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), description)
            val schedPart = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), schedule)
            
            val imagePart = if (coverImageFile != null) {
                val requestFile = okhttp3.RequestBody.create("image/*".toMediaTypeOrNull(), coverImageFile)
                okhttp3.MultipartBody.Part.createFormData("cover_image", coverImageFile.name, requestFile)
            } else null

            val response = apiService.updateHalaqoh(id, namePart, descPart, schedPart, imagePart)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to update halaqoh"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Get halaqoh details by ID
     */
    suspend fun getHalaqoh(id: Long): Result<Halaqoh> {
        return try {
            val response = apiService.getHalaqoh(id)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get halaqoh"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Join a halaqoh with code (student only)
     */
    suspend fun joinHalaqoh(code: String): Result<Halaqoh> {
        return try {
            val response = apiService.joinHalaqoh(JoinHalaqohRequest(code))
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to join halaqoh"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    /**
     * Refresh halaqoh access code
     */
    suspend fun refreshCode(id: Long): Result<String> {
        return try {
            val response = apiService.refreshHalaqohCode(id)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.code)
            } else {
                Result.failure(Exception("Failed to refresh code"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    /**
     * Remove student from halaqoh
     */
    suspend fun removeStudent(halaqohId: Long, studentId: Long): Result<Boolean> {
        return try {
            val response = apiService.removeStudent(halaqohId, studentId)
            if (response.isSuccessful) {
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to remove student"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Delete halaqoh
     */
    suspend fun deleteHalaqoh(id: Long): Result<Boolean> {
        return try {
            val response = apiService.deleteHalaqoh(id)
            if (response.isSuccessful) {
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to delete halaqoh"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Leave a halaqoh (student only)
     */
    suspend fun leaveHalaqoh(id: Long): Result<Boolean> {
        return try {
            val response = apiService.leaveHalaqoh(id)
            if (response.isSuccessful) {
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to leave halaqoh"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
