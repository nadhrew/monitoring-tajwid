package com.tajwidmonitor.ui.guru

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.Submission
import com.tajwidmonitor.data.repository.SubmissionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GradingUiState(
    val isLoading: Boolean = false,
    val submission: Submission? = null,
    val error: String? = null,
    val isSuccess: Boolean = false
)

@HiltViewModel
class GradingViewModel @Inject constructor(
    private val submissionRepository: SubmissionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(GradingUiState())
    val uiState: StateFlow<GradingUiState> = _uiState.asStateFlow()

    fun loadSubmission(id: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = submissionRepository.getSubmission(id)
            result.fold(
                onSuccess = { submission ->
                    _uiState.update { it.copy(isLoading = false, submission = submission) }
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun submitGrade(
        submissionId: Long,
        makhraj: String,
        sifat: String,
        mad: String,
        nunMim: String,
        kelancaran: String,
        notes: String
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                val scoreMakhraj = makhraj.toIntOrNull() ?: 0
                val scoreSifat = sifat.toIntOrNull() ?: 0
                val scoreMad = mad.toIntOrNull() ?: 0
                val scoreGunnah = 0 // Assuming gunnah is part of generic Tajwid score or not used in UI yet
                val scoreNunMim = nunMim.toIntOrNull() ?: 0
                val scoreKelancaran = kelancaran.toIntOrNull() ?: 0
                
                // Calculate total (simple average or weighted)
                val totalScore = (scoreMakhraj + scoreSifat + scoreMad + scoreNunMim + scoreKelancaran) / 5
                
                // Determine grade letter
                val gradeLetter = when {
                    totalScore >= 85 -> "A"
                    totalScore >= 75 -> "B"
                    totalScore >= 60 -> "C"
                    totalScore >= 50 -> "D"
                    else -> "E"
                }

                val result = submissionRepository.gradeSubmission(
                    submissionId = submissionId,
                    makhraj = scoreMakhraj,
                    sifat = scoreSifat,
                    mad = scoreMad,
                    gunnah = scoreGunnah,
                    kelancaran = scoreKelancaran,
                    totalScore = totalScore,
                    gradeLetter = gradeLetter,
                    notes = notes
                )

                result.fold(
                    onSuccess = {
                        _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                    },
                    onFailure = { error ->
                        _uiState.update { it.copy(isLoading = false, error = error.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message ?: "Invalid input") }
            }
        }
    }
    
    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
