package com.tajwidmonitor.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.User
import com.tajwidmonitor.data.model.UserRole
import com.tajwidmonitor.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val user: User? = null,
    val error: String? = null,
    val isLoginMode: Boolean = true, // true = login, false = register
    val selectedRole: UserRole = UserRole.SANTRI,
    val updateSuccess: Boolean = false
)

sealed class AuthEvent {
    data class LoginSuccess(val user: User) : AuthEvent()
    data class RegisterSuccess(val user: User) : AuthEvent()
    data class UploadSuccess(val message: String) : AuthEvent()
    data class Error(val message: String) : AuthEvent()
    object Logout : AuthEvent()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<AuthEvent>()
    val events: SharedFlow<AuthEvent> = _events.asSharedFlow()

    init {
        checkLoginStatus()
    }
    
    // ... existing functions (checkLoginStatus, login, register, logout, setLoginMode, setSelectedRole, clearError) ...

    private fun checkLoginStatus() {
        viewModelScope.launch {
            authRepository.isLoggedIn().collect { isLoggedIn ->
                if (isLoggedIn) {
                    val user = authRepository.getStoredUserOnce()
                    _uiState.update { it.copy(isLoggedIn = true, user = user) }
                } else {
                    _uiState.update { it.copy(isLoggedIn = false, user = null) }
                }
            }
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val role = _uiState.value.selectedRole.name.lowercase()
            val result = authRepository.login(username, password, role)
            
            result.fold(
                onSuccess = { user ->
                    _uiState.update { it.copy(isLoading = false, isLoggedIn = true, user = user) }
                    _events.emit(AuthEvent.LoginSuccess(user))
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                    _events.emit(AuthEvent.Error(error.message ?: "Login failed"))
                }
            )
        }
    }

    fun register(
        name: String,
        username: String,
        password: String,
        passwordConfirmation: String,
        role: UserRole, // Added role parameter
        phone: String,
        paymentProof: java.io.File? = null,
        certificationDocument: java.io.File? = null
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val roleString = role.name.lowercase()
            val result = authRepository.register(name, username, password, passwordConfirmation, roleString, phone, paymentProof, certificationDocument)
            
            result.fold(
                onSuccess = { user ->
                    _uiState.update { it.copy(isLoading = false, isLoggedIn = true, user = user) }
                    _events.emit(AuthEvent.RegisterSuccess(user))
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                    _events.emit(AuthEvent.Error(error.message ?: "Registration failed"))
                }
            )
        }
    }

    fun uploadCertification(file: java.io.File, details: String) {
        viewModelScope.launch {
             _uiState.update { it.copy(isLoading = true, error = null) }
             val result = authRepository.uploadCertification(file, details)
             result.fold(
                 onSuccess = {
                     _uiState.update { it.copy(isLoading = false) }
                     _events.emit(AuthEvent.UploadSuccess("Certification uploaded"))
                 },
                 onFailure = { error ->
                     _uiState.update { it.copy(isLoading = false, error = error.message) }
                     _events.emit(AuthEvent.Error(error.message ?: "Upload failed"))
                 }
             )
        }
    }

    fun logout() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            authRepository.logout()
            _uiState.update { it.copy(isLoading = false, isLoggedIn = false, user = null) }
            _events.emit(AuthEvent.Logout)
        }
    }

    fun setLoginMode(isLogin: Boolean) {
        _uiState.update { it.copy(isLoginMode = isLogin, error = null) }
    }

    fun setSelectedRole(role: UserRole) {
        _uiState.update { it.copy(selectedRole = role) }
    }

    fun uploadAvatar(file: java.io.File) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = authRepository.uploadAvatar(file)
            result.fold(
                onSuccess = { user ->
                    _uiState.update { it.copy(isLoading = false, user = user) }
                    _events.emit(AuthEvent.UploadSuccess("Profile photo updated"))
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                    _events.emit(AuthEvent.Error(error.message ?: "Update failed"))
                }
            )
        }
    }

    fun updateProfile(name: String, username: String?, password: String?) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, updateSuccess = false) }
            val result = authRepository.updateProfile(name, username, password)
            result.fold(
                onSuccess = { user ->
                    _uiState.update { it.copy(isLoading = false, user = user, updateSuccess = true) }
                    _events.emit(AuthEvent.UploadSuccess("Profile updated successfully"))
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                    _events.emit(AuthEvent.Error(error.message ?: "Update failed"))
                }
            )
        }
    }

    fun googleLogin(googleId: String, name: String, photoUrl: String?) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val result = authRepository.googleLogin(googleId, name, photoUrl)
            
            result.fold(
                onSuccess = { user ->
                    _uiState.update { it.copy(isLoading = false, isLoggedIn = true, user = user) }
                    _events.emit(AuthEvent.LoginSuccess(user))
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                    _events.emit(AuthEvent.Error(error.message ?: "Google Login failed"))
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
