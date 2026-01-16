package com.tajwidmonitor.ui.guru

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CreateTaskUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class CreateTaskViewModel @Inject constructor(
    private val taskRepository: TaskRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateTaskUiState())
    val uiState: StateFlow<CreateTaskUiState> = _uiState.asStateFlow()

    // Retrieve halaqohId from navigation arguments if available
    val halaqohId: Long? = savedStateHandle.get<Long>("halaqohId")?.takeIf { it != -1L }

    fun createTask(
        halaqohId: Long,
        title: String,
        surahName: String,
        ayatStart: String,
        ayatEnd: String,
        deadline: String,
        notes: String?
    ) {
        val start = ayatStart.toIntOrNull()
        val end = ayatEnd.toIntOrNull()

        if (start == null || end == null) {
            _uiState.update { it.copy(error = "Ayat start and end must be numbers") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, message = null) }
            
            // For now title uses surah name + ayat range as default if empty, or passed explicitly
            // But the UI might not have a separate title field based on the design we saw.
            // Let's assume title is "Setoran [Surah] [Ayat]"
            val taskTitle = title.ifBlank { "Setoran $surahName $ayatStart-$ayatEnd" }

            val result = taskRepository.createTask(
                halaqohId = halaqohId,
                title = taskTitle,
                surahName = surahName,
                ayatStart = start,
                ayatEnd = end,
                deadline = deadline,
                description = notes
            )
            
            result.fold(
                onSuccess = {
                    _uiState.update { state -> 
                        state.copy(isLoading = false, isSuccess = true, message = "Task created successfully") 
                    }
                },
                onFailure = { e ->
                    _uiState.update { state -> 
                        state.copy(isLoading = false, error = e.message ?: "Failed to create task") 
                    }
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
    
    fun resetSuccess() {
        _uiState.update { it.copy(isSuccess = false) }
    }
}
