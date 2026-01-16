package com.tajwidmonitor.ui.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.api.Material
import com.tajwidmonitor.data.repository.MaterialRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TajwidMaterialsUiState(
    val isLoading: Boolean = false,
    val materials: List<Material> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class TajwidMaterialsViewModel @Inject constructor(
    private val materialRepository: MaterialRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TajwidMaterialsUiState())
    val uiState: StateFlow<TajwidMaterialsUiState> = _uiState.asStateFlow()

    init {
        loadMaterials()
    }

    fun loadMaterials() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            materialRepository.getMaterials().fold(
                onSuccess = { materials ->
                    _uiState.update { it.copy(isLoading = false, materials = materials) }
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }
}
