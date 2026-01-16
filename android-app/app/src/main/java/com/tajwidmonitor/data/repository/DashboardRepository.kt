package com.tajwidmonitor.data.repository

import com.tajwidmonitor.data.api.DashboardData
import com.tajwidmonitor.data.api.TajwidApiService
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for Dashboard operations
 */
@Singleton
class DashboardRepository @Inject constructor(
    private val apiService: TajwidApiService
) {
    /**
     * Get teacher dashboard data
     */
    suspend fun getTeacherDashboard(): Result<DashboardData> {
        return try {
            val response = apiService.getTeacherDashboard()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.data)
            } else {
                Result.failure(Exception("Failed to get dashboard data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
