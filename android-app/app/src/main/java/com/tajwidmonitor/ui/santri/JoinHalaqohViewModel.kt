package com.tajwidmonitor.ui.santri

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.repository.HalaqohRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class JoinHalaqohUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
    val joinedHalaqohId: Long? = null
)

@HiltViewModel
class JoinHalaqohViewModel @Inject constructor(
    private val halaqohRepository: HalaqohRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(JoinHalaqohUiState())
    val uiState: StateFlow<JoinHalaqohUiState> = _uiState.asStateFlow()

    fun joinHalaqoh(code: String) {
        if (code.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val result = halaqohRepository.joinHalaqoh(code)
            
            result.fold(
                onSuccess = { halaqoh ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            isSuccess = true,
                            joinedHalaqohId = halaqoh.id
                        ) 
                    }
                },
                onFailure = { error ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            error = error.message ?: "Gagal bergabung dengan halaqoh"
                        ) 
                    }
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
    
    fun resetState() {
        _uiState.value = JoinHalaqohUiState()
    }
}
