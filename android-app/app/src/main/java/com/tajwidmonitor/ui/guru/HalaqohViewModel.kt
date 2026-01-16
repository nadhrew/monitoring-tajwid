package com.tajwidmonitor.ui.guru

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.Halaqoh
import com.tajwidmonitor.data.repository.HalaqohRepository
import com.tajwidmonitor.navigation.NavArgs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HalaqohUiState(
    val isLoading: Boolean = false,
    val halaqoh: Halaqoh? = null,
    val error: String? = null,
    val message: String? = null
)

@HiltViewModel
class HalaqohViewModel @Inject constructor(
    private val halaqohRepository: HalaqohRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(HalaqohUiState())
    val uiState: StateFlow<HalaqohUiState> = _uiState.asStateFlow()

    private val halaqohId: Long = checkNotNull(savedStateHandle[NavArgs.HALAQOH_ID])

    init {
        loadHalaqoh()
    }

    fun loadHalaqoh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = halaqohRepository.getHalaqoh(halaqohId)
            result.fold(
                onSuccess = { halaqoh ->
                    _uiState.update { it.copy(isLoading = false, halaqoh = halaqoh) }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }

    fun refreshCode() {
        val currentHalaqoh = _uiState.value.halaqoh ?: return
        
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, message = null) }
            val result = halaqohRepository.refreshCode(currentHalaqoh.id)
            result.fold(
                onSuccess = { newCode ->
                     _uiState.update { currentState ->
                         val updatedHalaqoh = currentState.halaqoh?.copy(code = newCode)
                         currentState.copy(
                             isLoading = false, 
                             halaqoh = updatedHalaqoh,
                             message = "Code refreshed"
                         )
                     }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }
    
    fun removeMember(studentId: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = halaqohRepository.removeStudent(halaqohId, studentId)
            result.fold(
                onSuccess = {
                    loadHalaqoh() // Reload to update list
                    _uiState.update { it.copy(message = "Student removed") }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }

    fun deleteHalaqoh(onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = halaqohRepository.deleteHalaqoh(halaqohId)
            result.fold(
                onSuccess = {
                    onSuccess()
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }
    
    fun updateHalaqoh(
        name: String,
        description: String,
        schedule: String,
        coverImageFile: java.io.File? = null
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, message = null) }
            val result = halaqohRepository.updateHalaqoh(halaqohId, name, description, schedule, coverImageFile)
            result.fold(
                onSuccess = { updatedHalaqoh ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            halaqoh = updatedHalaqoh,
                            message = "Halaqoh updated successfully"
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
}
