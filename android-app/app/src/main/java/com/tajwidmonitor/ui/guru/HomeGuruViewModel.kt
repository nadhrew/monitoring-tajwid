package com.tajwidmonitor.ui.guru

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.User
import com.tajwidmonitor.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

import com.tajwidmonitor.data.api.DashboardData
import com.tajwidmonitor.data.repository.DashboardRepository

data class HomeGuruUiState(
    val user: User? = null,
    val isLoading: Boolean = false,
    val dashboardData: DashboardData? = null,
    val error: String? = null
)

@HiltViewModel
class HomeGuruViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val dashboardRepository: DashboardRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeGuruUiState())
    val uiState: StateFlow<HomeGuruUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
        loadDashboardData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            authRepository.getStoredUser().collect { user ->
                _uiState.update { it.copy(user = user) }
            }
        }
    }
    
    fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            dashboardRepository.getTeacherDashboard().fold(
                onSuccess = { data ->
                    _uiState.update { it.copy(isLoading = false, dashboardData = data) }
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }
}
