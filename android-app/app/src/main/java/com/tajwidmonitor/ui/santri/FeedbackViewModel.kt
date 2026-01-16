package com.tajwidmonitor.ui.santri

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

sealed class FeedbackUiState {
    object Loading : FeedbackUiState()
    data class Success(val submission: Submission) : FeedbackUiState()
    data class Error(val message: String) : FeedbackUiState()
}

@HiltViewModel
class FeedbackViewModel @Inject constructor(
    private val submissionRepository: SubmissionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<FeedbackUiState>(FeedbackUiState.Loading)
    val uiState: StateFlow<FeedbackUiState> = _uiState.asStateFlow()

    fun getFeedback(submissionId: Long) {
        viewModelScope.launch {
            _uiState.value = FeedbackUiState.Loading
            val result = submissionRepository.getSubmission(submissionId)
            result.onSuccess { submission ->
                _uiState.value = FeedbackUiState.Success(submission)
            }.onFailure { error ->
                _uiState.value = FeedbackUiState.Error(error.message ?: "Failed to load feedback")
            }
        }
    }
}
