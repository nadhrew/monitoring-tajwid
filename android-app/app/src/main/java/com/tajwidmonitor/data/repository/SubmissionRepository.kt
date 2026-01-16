package com.tajwidmonitor.data.repository

import com.tajwidmonitor.data.api.TajwidApiService
import com.tajwidmonitor.data.model.*
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for Submission operations
 */
@Singleton
class SubmissionRepository @Inject constructor(
    private val apiService: TajwidApiService
) {
    /**
     * Get submission details
     */
    suspend fun getSubmission(id: Long): Result<Submission> {
        return try {
            val response = apiService.getSubmission(id)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get submission"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Get all submissions for teacher (with optional status filter)
     */
    suspend fun getTeacherSubmissions(status: String? = null): Result<List<Submission>> {
        return try {
            val response = apiService.getTeacherSubmissions(status)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get submissions"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Grade a submission (teacher only)
     */
    suspend fun gradeSubmission(
        submissionId: Long,
        makhraj: Int,
        sifat: Int,
        mad: Int,
        gunnah: Int,
        kelancaran: Int,
        totalScore: Int,
        gradeLetter: String,
        notes: String?
    ): Result<Submission> {
        return try {
            val request = GradeSubmissionRequest(
                scoreMakhraj = makhraj,
                scoreSifat = sifat,
                scoreMad = mad,
                scoreGunnah = gunnah,
                scoreKelancaran = kelancaran,
                totalScore = totalScore,
                gradeLetter = gradeLetter,
                notes = notes
            )
            val response = apiService.gradeSubmission(submissionId, request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to grade submission"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
