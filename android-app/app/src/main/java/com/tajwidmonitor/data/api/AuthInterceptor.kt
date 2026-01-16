package com.tajwidmonitor.data.api

import com.tajwidmonitor.data.local.TokenManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

/**
 * OkHttp Interceptor that adds Bearer token to all authenticated requests
 */
@Singleton
class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
) : Interceptor {
    
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        
        // Skip auth header for login and register endpoints
        val path = originalRequest.url.encodedPath
        if (path.endsWith("/login") || path.endsWith("/register")) {
            return chain.proceed(originalRequest)
        }
        
        // Get token synchronously (interceptor runs on OkHttp thread)
        val token = runBlocking {
            tokenManager.getToken().first()
        }
        
        // If no token, proceed without auth header
        if (token.isNullOrBlank()) {
            return chain.proceed(originalRequest)
        }
        
        // Add Bearer token to request
        val authenticatedRequest = originalRequest.newBuilder()
            .header("Authorization", "Bearer $token")
            .header("Accept", "application/json")
            .build()
        
        return chain.proceed(authenticatedRequest)
    }
}
