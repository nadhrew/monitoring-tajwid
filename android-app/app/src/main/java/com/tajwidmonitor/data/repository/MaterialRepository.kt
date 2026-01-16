package com.tajwidmonitor.data.repository

import com.tajwidmonitor.data.api.TajwidApiService
import com.tajwidmonitor.data.api.Material
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for Material operations
 */
@Singleton
class MaterialRepository @Inject constructor(
    private val apiService: TajwidApiService
) {
    /**
     * Get all materials
     */
    suspend fun getMaterials(): Result<List<Material>> {
        return try {
            val response = apiService.getMaterials()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get materials"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Get material details
     */
    suspend fun getMaterial(id: Long): Result<Material> {
        return try {
            val response = apiService.getMaterial(id)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get material"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
