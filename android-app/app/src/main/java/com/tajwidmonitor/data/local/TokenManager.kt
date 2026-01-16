package com.tajwidmonitor.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.tajwidmonitor.data.model.User
import com.tajwidmonitor.data.model.UserRole
import com.tajwidmonitor.data.model.UserStatus
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")

/**
 * Manages authentication token and user session data using DataStore
 */
@Singleton
class TokenManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val TOKEN_KEY = stringPreferencesKey("auth_token")
        private val USER_ID_KEY = longPreferencesKey("user_id")
        private val USER_NAME_KEY = stringPreferencesKey("user_name")
        private val USER_USERNAME_KEY = stringPreferencesKey("user_username")
        private val USER_ROLE_KEY = stringPreferencesKey("user_role")
        private val USER_STATUS_KEY = stringPreferencesKey("user_status")
        private val USER_PHONE_KEY = stringPreferencesKey("user_phone")
        private val USER_PHOTO_KEY = stringPreferencesKey("user_photo")
    }
    
    /**
     * Get stored authentication token
     */
    fun getToken(): Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[TOKEN_KEY]
    }
    
    /**
     * Save authentication token
     */
    suspend fun saveToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
        }
    }
    
    /**
     * Save user data to persistent storage
     */
    suspend fun saveUser(user: User) {
        context.dataStore.edit { preferences ->
            preferences[USER_ID_KEY] = user.id
            preferences[USER_NAME_KEY] = user.name
            preferences[USER_USERNAME_KEY] = user.username
            preferences[USER_ROLE_KEY] = user.role.name.lowercase()
            preferences[USER_STATUS_KEY] = user.status.name.lowercase()
            user.phone?.let { preferences[USER_PHONE_KEY] = it }
            user.profilePhoto?.let { preferences[USER_PHOTO_KEY] = it }
        }
    }
    
    /**
     * Get stored user data
     */
    fun getUser(): Flow<User?> = context.dataStore.data.map { preferences ->
        val id = preferences[USER_ID_KEY] ?: return@map null
        val name = preferences[USER_NAME_KEY] ?: return@map null
        val username = preferences[USER_USERNAME_KEY] ?: return@map null
        val roleStr = preferences[USER_ROLE_KEY] ?: return@map null
        val statusStr = preferences[USER_STATUS_KEY] ?: return@map null
        
        val role = when (roleStr) {
            "admin" -> UserRole.ADMIN
            "guru" -> UserRole.GURU
            else -> UserRole.SANTRI
        }
        
        val status = when (statusStr) {
            "pending" -> UserStatus.PENDING
            "rejected" -> UserStatus.REJECTED
            else -> UserStatus.ACTIVE
        }
        
        User(
            id = id,
            name = name,
            username = username,
            phone = preferences[USER_PHONE_KEY],
            role = role,
            status = status,
            profilePhoto = preferences[USER_PHOTO_KEY]
        )
    }
    
    /**
     * Check if user is logged in
     */
    fun isLoggedIn(): Flow<Boolean> = getToken().map { !it.isNullOrBlank() }
    
    /**
     * Clear all stored data (logout)
     */
    suspend fun clearAll() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
