package com.tajwidmonitor.data.repository

import com.tajwidmonitor.data.api.TajwidApiService
import com.tajwidmonitor.data.model.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for Task operations
 */
@Singleton
class TaskRepository @Inject constructor(
    private val apiService: TajwidApiService
) {
    /**
     * Get all tasks for student
     */
    suspend fun getStudentTasks(): Result<List<Task>> {
        return try {
            val response = apiService.getStudentTasks()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get tasks"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Create a new task in a halaqoh (teacher only)
     */
    suspend fun createTask(
        halaqohId: Long,
        title: String,
        surahName: String,
        ayatStart: Int,
        ayatEnd: Int,
        deadline: String,
        description: String? = null
    ): Result<Task> {
        return try {
            val request = CreateTaskRequest(
                title = title,
                surahName = surahName, 
                ayatStart = ayatStart, 
                ayatEnd = ayatEnd, 
                deadline = deadline, 
                description = description
            )
            val response = apiService.createTask(halaqohId, request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to create task"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Submit a task with audio recording (student only)
     */
    /**
     * Submit a task with audio recording (student only)
     */
    suspend fun submitTask(
        taskId: Long,
        audioFile: File,
        durationSeconds: Int, // Added duration
        notes: String? = null
    ): Result<Submission> {
        return try {
            // Changed "audio" to "audio_file" to match backend
            val audioPart = MultipartBody.Part.createFormData(
                "audio_file",
                audioFile.name,
                audioFile.asRequestBody("audio/mp4".toMediaTypeOrNull())
            )
            val durationPart = durationSeconds.toString().toRequestBody("text/plain".toMediaTypeOrNull())
            val notesPart = notes?.toRequestBody("text/plain".toMediaTypeOrNull())
            
            val response = apiService.submitTask(taskId, audioPart, durationPart, notesPart)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to submit task: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Get submissions for a task (teacher only)
     */
    suspend fun getTaskSubmissions(taskId: Long): Result<List<Submission>> {
        return try {
            val response = apiService.getTaskSubmissions(taskId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get submissions"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
