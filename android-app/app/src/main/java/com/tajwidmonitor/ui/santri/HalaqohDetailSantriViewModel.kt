package com.tajwidmonitor.ui.santri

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

data class HalaqohDetailSantriUiState(
    val isLoading: Boolean = false,
    val halaqoh: Halaqoh? = null,
    val error: String? = null,
    val message: String? = null,
    val isLeft: Boolean = false
)

@HiltViewModel
class HalaqohDetailSantriViewModel @Inject constructor(
    private val halaqohRepository: HalaqohRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(HalaqohDetailSantriUiState())
    val uiState: StateFlow<HalaqohDetailSantriUiState> = _uiState.asStateFlow()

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

    fun leaveHalaqoh(onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = halaqohRepository.leaveHalaqoh(halaqohId)
            result.fold(
                onSuccess = {
                    _uiState.update { it.copy(isLoading = false, isLeft = true) }
                    onSuccess()
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null, error = null) }
    }
}
