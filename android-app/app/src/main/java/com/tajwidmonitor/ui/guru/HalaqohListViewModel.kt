package com.tajwidmonitor.ui.guru

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.Halaqoh
import com.tajwidmonitor.data.repository.HalaqohRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HalaqohListUiState(
    val isLoading: Boolean = false,
    val halaqohList: List<Halaqoh> = emptyList(),
    val error: String? = null,
    val message: String? = null
)

@HiltViewModel
class HalaqohListViewModel @Inject constructor(
    private val halaqohRepository: HalaqohRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HalaqohListUiState())
    val uiState: StateFlow<HalaqohListUiState> = _uiState.asStateFlow()

    init {
        loadHalaqohs()
    }

    fun loadHalaqohs() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = halaqohRepository.getTeacherHalaqohs()
            result.fold(
                onSuccess = { halaqohs ->
                    _uiState.update { it.copy(isLoading = false, halaqohList = halaqohs) }
                },
                onFailure = { e ->
                    // Keep existing list but show error? Or clear list?
                    // For now, just show error
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }

    fun createHalaqoh(name: String, description: String?, schedule: String?) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, message = null) }
            val result = halaqohRepository.createHalaqoh(name, description, schedule)
            result.fold(
                onSuccess = { halaqoh ->
                    _uiState.update { currentState ->
                        val updatedList = currentState.halaqohList + halaqoh
                        currentState.copy(
                            isLoading = false,
                            halaqohList = updatedList,
                            message = "Halaqoh created successfully"
                        )
                    }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }
    
    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
