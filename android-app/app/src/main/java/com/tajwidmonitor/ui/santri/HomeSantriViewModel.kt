package com.tajwidmonitor.ui.santri

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.*
import com.tajwidmonitor.data.repository.AuthRepository
import com.tajwidmonitor.data.repository.HalaqohRepository
import com.tajwidmonitor.data.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeSantriUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val halaqohs: List<Halaqoh> = emptyList(),
    val activeTasks: List<Task> = emptyList(),
    val completedTasks: List<Task> = emptyList(),
    val error: String? = null,
    val hasJoinedHalaqoh: Boolean = false
)

@HiltViewModel
class HomeSantriViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val halaqohRepository: HalaqohRepository,
    private val taskRepository: TaskRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeSantriUiState())
    val uiState: StateFlow<HomeSantriUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            authRepository.getStoredUser().collect { user ->
                _uiState.update { it.copy(user = user) }
            }
        }
    }

    fun refreshData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            // Load halaqohs
            val halaqohResult = halaqohRepository.getStudentHalaqohs()
            halaqohResult.fold(
                onSuccess = { halaqohs ->
                    _uiState.update { 
                        it.copy(
                            halaqohs = halaqohs,
                            hasJoinedHalaqoh = halaqohs.isNotEmpty()
                        ) 
                    }
                },
                onFailure = { error ->
                    _uiState.update { it.copy(error = error.message) }
                }
            )
            
            // Load tasks
            val taskResult = taskRepository.getStudentTasks()
            taskResult.fold(
                onSuccess = { tasks ->
                    val (completed, active) = tasks.partition { it.isSubmitted == true }
                    _uiState.update { 
                        it.copy(
                            activeTasks = active,
                            completedTasks = completed,
                            isLoading = false
                        ) 
                    }
                },
                onFailure = { error ->
                    _uiState.update { it.copy(error = error.message, isLoading = false) }
                }
            )
        }
    }

    fun joinHalaqoh(code: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val result = halaqohRepository.joinHalaqoh(code)
            result.fold(
                onSuccess = { halaqoh ->
                    val currentHalaqohs = _uiState.value.halaqohs.toMutableList()
                    currentHalaqohs.add(halaqoh)
                    _uiState.update { 
                        it.copy(
                            halaqohs = currentHalaqohs,
                            hasJoinedHalaqoh = true,
                            isLoading = false
                        ) 
                    }
                },
                onFailure = { error ->
                    _uiState.update { it.copy(error = error.message, isLoading = false) }
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
