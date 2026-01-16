package com.tajwidmonitor.data.repository

import com.tajwidmonitor.data.api.TajwidApiService
import com.tajwidmonitor.data.local.TokenManager
import com.tajwidmonitor.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton
import okhttp3.MediaType.Companion.toMediaTypeOrNull

/**
 * Repository for authentication operations
 */
@Singleton
class AuthRepository @Inject constructor(
    private val apiService: TajwidApiService,
    private val tokenManager: TokenManager
) {
    /**
     * Login with username and password
     */
    suspend fun login(username: String, password: String, role: String): Result<User> {
        return try {
            val response = apiService.login(LoginRequest(username, password, role))
            if (response.isSuccessful && response.body() != null) {
                val authResponse = response.body()!!
                if (authResponse.token != null) {
                    tokenManager.saveToken(authResponse.token)
                    tokenManager.saveUser(authResponse.user)
                    Result.success(authResponse.user)
                } else {
                    Result.failure(Exception("Login successful but no token received"))
                }
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Login failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Register new user
     */
    suspend fun register(
        name: String,
        username: String,
        password: String,
        passwordConfirmation: String,
        role: String,
        phone: String,
        paymentProof: java.io.File? = null,
        certificationDocument: java.io.File? = null
    ): Result<User> {
        return try {
            val parts = mutableMapOf<String, okhttp3.RequestBody>()
            
            fun createPart(value: String): okhttp3.RequestBody {
                return okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), value)
            }
            
            parts["name"] = createPart(name)
            parts["username"] = createPart(username)
            parts["password"] = createPart(password)
            parts["password_confirmation"] = createPart(passwordConfirmation)
            parts["role"] = createPart(role)
            parts["phone"] = createPart(phone)

            var paymentPart: okhttp3.MultipartBody.Part? = null
            if (paymentProof != null) {
                val requestFile = okhttp3.RequestBody.create("image/*".toMediaTypeOrNull(), paymentProof)
                paymentPart = okhttp3.MultipartBody.Part.createFormData("payment_proof", paymentProof.name, requestFile)
            }

            var certificationPart: okhttp3.MultipartBody.Part? = null
            if (certificationDocument != null) {
                val requestFile = okhttp3.RequestBody.create("application/pdf".toMediaTypeOrNull(), certificationDocument)
                certificationPart = okhttp3.MultipartBody.Part.createFormData("certification_document", certificationDocument.name, requestFile)
            }

            val response = apiService.register(parts, paymentPart, certificationPart)
            if (response.isSuccessful && response.body() != null) {
                val authResponse = response.body()!!
                if (authResponse.token != null) {
                    tokenManager.saveToken(authResponse.token)
                    tokenManager.saveUser(authResponse.user)
                    Result.success(authResponse.user)
                } else {
                    Result.failure(Exception("Registration successful but no token received"))
                }
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Registration failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Logout current user
     */
    suspend fun logout(): Result<Unit> {
        return try {
            apiService.logout()
            tokenManager.clearAll()
            Result.success(Unit)
        } catch (e: Exception) {
            // Clear local data even if API call fails
            tokenManager.clearAll()
            Result.success(Unit)
        }
    }

    /**
     * Google Login
     */
    suspend fun googleLogin(googleId: String, name: String, photoUrl: String?): Result<User> {
        return try {
            val request = GoogleLoginRequest(googleId, name, photoUrl)
            val response = apiService.googleLogin(request)
            if (response.isSuccessful && response.body() != null) {
                val authResponse = response.body()!!
                if (authResponse.token != null) {
                    tokenManager.saveToken(authResponse.token)
                    tokenManager.saveUser(authResponse.user)
                    Result.success(authResponse.user)
                } else {
                    Result.failure(Exception("Login successful but no token received"))
                }
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Google Login failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get current user from API
     */
    suspend fun getCurrentUser(): Result<User> {
        return try {
            val response = apiService.getUser()
            if (response.isSuccessful && response.body() != null) {
                val user = response.body()!!
                tokenManager.saveUser(user)
                Result.success(user)
            } else {
                Result.failure(Exception("Failed to get user"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Update user profile
     */
    suspend fun updateProfile(name: String, username: String?, password: String?): Result<User> {
        return try {
            val response = apiService.updateProfile(UpdateProfileRequest(name, username, password))
            if (response.isSuccessful && response.body() != null) {
                val user = response.body()!!.user
                tokenManager.saveUser(user)
                Result.success(user)
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Update failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Get stored user from local storage
     */
    fun getStoredUser(): Flow<User?> = tokenManager.getUser()

    /**
     * Check if user is logged in
     */
    fun isLoggedIn(): Flow<Boolean> = tokenManager.isLoggedIn()

    /**
     * Get stored user synchronously (for one-time checks)
     */
    suspend fun getStoredUserOnce(): User? = tokenManager.getUser().first()
    /**
     * Upload certification document
     */
    suspend fun uploadCertification(document: java.io.File, details: String): Result<Unit> {
        return try {
            val requestFile = okhttp3.RequestBody.create("image/*".toMediaTypeOrNull(), document)
            val documentPart = okhttp3.MultipartBody.Part.createFormData("document", document.name, requestFile)
            val detailsPart = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), details)
            
            val response = apiService.uploadCertification(documentPart, detailsPart)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Upload failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Upload avatar
     */
    suspend fun uploadAvatar(file: java.io.File): Result<User> {
        return try {
            val requestFile = okhttp3.RequestBody.create("image/*".toMediaTypeOrNull(), file)
            val avatarPart = okhttp3.MultipartBody.Part.createFormData("avatar", file.name, requestFile)
            
            val response = apiService.uploadAvatar(avatarPart)
            if (response.isSuccessful && response.body() != null) {
                val user = response.body()!!.user
                tokenManager.saveUser(user)
                Result.success(user)
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Upload failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
