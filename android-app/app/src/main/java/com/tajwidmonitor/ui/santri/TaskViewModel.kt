package com.tajwidmonitor.ui.santri

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.Submission
import com.tajwidmonitor.data.model.Task
import com.tajwidmonitor.data.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskRepository: TaskRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<TaskUiState>(TaskUiState.Loading)
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    private val _taskDetailState = MutableStateFlow<TaskDetailUiState>(TaskDetailUiState.Loading)
    val taskDetailState: StateFlow<TaskDetailUiState> = _taskDetailState.asStateFlow()

    private val _submissionState = MutableStateFlow<SubmissionState>(SubmissionState.Idle)
    val submissionState: StateFlow<SubmissionState> = _submissionState.asStateFlow()
    
    // Cache tasks for detail view
    private var tasksCache: List<Task> = emptyList()

    fun fetchStudentTasks() {
        viewModelScope.launch {
            _uiState.value = TaskUiState.Loading
            val result = taskRepository.getStudentTasks()
            result.onSuccess { tasks ->
                tasksCache = tasks
                _uiState.value = TaskUiState.Success(tasks)
            }.onFailure { error ->
                _uiState.value = TaskUiState.Error(error.message ?: "Unknown error")
            }
        }
    }

    fun getTask(taskId: Long) {
        // Try to find in cache first
        val cachedTask = tasksCache.find { it.id == taskId }
        if (cachedTask != null) {
            _taskDetailState.value = TaskDetailUiState.Success(cachedTask)
            return
        }

        // If not in cache, we might need to fetch (or if deep linked)
        // For now, reload all tasks if cache is empty
        viewModelScope.launch {
            _taskDetailState.value = TaskDetailUiState.Loading
            val result = taskRepository.getStudentTasks()
            result.onSuccess { tasks ->
                tasksCache = tasks
                val task = tasks.find { it.id == taskId }
                if (task != null) {
                    _taskDetailState.value = TaskDetailUiState.Success(task)
                } else {
                    _taskDetailState.value = TaskDetailUiState.Error("Task not found")
                }
            }.onFailure { error ->
                _taskDetailState.value = TaskDetailUiState.Error(error.message ?: "Unknown error")
            }
        }
    }

    fun submitTask(taskId: Long, audioFile: File, duration: Int, notes: String?) {
        viewModelScope.launch {
            _submissionState.value = SubmissionState.Loading
            val result = taskRepository.submitTask(taskId, audioFile, duration, notes)
            result.onSuccess {
                _submissionState.value = SubmissionState.Success
                // Refresh task detail to show submission status if needed
                getTask(taskId) // Refresh local state if possible, though BE update might be needed
            }.onFailure { error ->
                _submissionState.value = SubmissionState.Error(error.message ?: "Submission failed")
            }
        }
    }
    
    fun resetSubmissionState() {
        _submissionState.value = SubmissionState.Idle
    }
}

sealed class TaskUiState {
    object Loading : TaskUiState()
    data class Success(val tasks: List<Task>) : TaskUiState()
    data class Error(val message: String) : TaskUiState()
}

sealed class TaskDetailUiState {
    object Loading : TaskDetailUiState()
    data class Success(val task: Task) : TaskDetailUiState()
    data class Error(val message: String) : TaskDetailUiState()
}

sealed class SubmissionState {
    object Idle : SubmissionState()
    object Loading : SubmissionState()
    object Success : SubmissionState()
    data class Error(val message: String) : SubmissionState()
}
