package com.tajwidmonitor.ui.guru

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.Submission
import com.tajwidmonitor.data.repository.SubmissionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubmissionsViewModel @Inject constructor(
    private val submissionRepository: SubmissionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<SubmissionsUiState>(SubmissionsUiState.Loading)
    val uiState: StateFlow<SubmissionsUiState> = _uiState.asStateFlow()

    private val _detailState = MutableStateFlow<SubmissionDetailUiState>(SubmissionDetailUiState.Loading)
    val detailState: StateFlow<SubmissionDetailUiState> = _detailState.asStateFlow()

    private val _gradingState = MutableStateFlow<GradingState>(GradingState.Idle)
    val gradingState: StateFlow<GradingState> = _gradingState.asStateFlow()

    // Cache to avoid constant refetching
    private var allSubmissions: List<Submission> = emptyList()

    fun fetchSubmissions(status: String? = null) {
        viewModelScope.launch {
            _uiState.value = SubmissionsUiState.Loading
            val result = submissionRepository.getTeacherSubmissions(status)
            result.onSuccess { submissions ->
                allSubmissions = submissions
                _uiState.value = SubmissionsUiState.Success(submissions)
            }.onFailure { error ->
                _uiState.value = SubmissionsUiState.Error(error.message ?: "Unknown error")
            }
        }
    }

    fun getSubmission(id: Long) {
        // Try local cache first
        val cached = allSubmissions.find { it.id == id }
        if (cached != null) {
            _detailState.value = SubmissionDetailUiState.Success(cached)
            // Fetch fresh copy in background? Maybe later.
            // But we should fetch fresh to get the audio URL if it's not full
            fetchSubmissionDetail(id)
        } else {
            fetchSubmissionDetail(id)
        }
    }

    private fun fetchSubmissionDetail(id: Long) {
        viewModelScope.launch {
            // Only set loading if we didn't have a cache hit or if we want to show refresh
            if (_detailState.value !is SubmissionDetailUiState.Success) {
                _detailState.value = SubmissionDetailUiState.Loading
            }
            
            val result = submissionRepository.getSubmission(id)
            result.onSuccess { submission ->
                _detailState.value = SubmissionDetailUiState.Success(submission)
            }.onFailure { error ->
                _detailState.value = SubmissionDetailUiState.Error(error.message ?: "Unknown error")
            }
        }
    }

    fun gradeSubmission(
        id: Long,
        makhraj: Int,
        sifat: Int,
        mad: Int,
        gunnah: Int,
        kelancaran: Int,
        totalScore: Int,
        gradeLetter: String,
        notes: String?
    ) {
        viewModelScope.launch {
            _gradingState.value = GradingState.Loading
            
            val result = submissionRepository.gradeSubmission(
                id, makhraj, sifat, mad, gunnah, kelancaran, totalScore, gradeLetter, notes
            )
            result.onSuccess {
                _gradingState.value = GradingState.Success
                // Refresh detail
                fetchSubmissionDetail(id)
                // Also Refresh list if needed
                fetchSubmissions() 
            }.onFailure { error ->
                _gradingState.value = GradingState.Error(error.message ?: "Grading failed")
            }
        }
    }
    
    fun resetGradingState() {
        _gradingState.value = GradingState.Idle
    }
}

sealed class SubmissionsUiState {
    object Loading : SubmissionsUiState()
    data class Success(val submissions: List<Submission>) : SubmissionsUiState()
    data class Error(val message: String) : SubmissionsUiState()
}

sealed class SubmissionDetailUiState {
    object Loading : SubmissionDetailUiState()
    data class Success(val submission: Submission) : SubmissionDetailUiState()
    data class Error(val message: String) : SubmissionDetailUiState()
}

sealed class GradingState {
    object Idle : GradingState()
    object Loading : GradingState()
    object Success : GradingState()
    data class Error(val message: String) : GradingState()
}
