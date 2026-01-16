package com.tajwidmonitor.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tajwidmonitor.data.model.Message
import com.tajwidmonitor.data.model.User
import com.tajwidmonitor.data.repository.AuthRepository
import com.tajwidmonitor.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChatUiState(
    val messages: List<Message> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentUser: User? = null
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    private var halaqohId: Long = 0
    private var isPolling = false

    init {
        getCurrentUser()
    }   

    private fun getCurrentUser() {
        viewModelScope.launch {
            authRepository.getStoredUser().collect { user ->
                if (user != null) {
                    _uiState.update { it.copy(currentUser = user) }
                }
            }
        }
    }

    fun setHalaqohId(id: Long) {
        if (halaqohId != id) {
            halaqohId = id
            startPolling()
        }
    }

    private fun startPolling() {
        if (isPolling) return
        isPolling = true
        viewModelScope.launch {
            while (true) {
                if (halaqohId != 0L) {
                    fetchMessages(showLoading = _uiState.value.messages.isEmpty())
                }
                delay(3000) // Poll every 3 seconds
            }
        }
    }

    fun fetchMessages(showLoading: Boolean = false) {
        viewModelScope.launch {
            if (showLoading) _uiState.update { it.copy(isLoading = true) }
            
            chatRepository.getMessages(halaqohId).collect { result ->
                result.onSuccess { messages ->
                    _uiState.update { it.copy(messages = messages, isLoading = false, error = null) }
                }
                result.onFailure { error ->
                    _uiState.update { it.copy(isLoading = false, error = error.message) }
                }
            }
        }
    }

    fun sendMessage(content: String) {
        if (content.isBlank()) return

        viewModelScope.launch {
            chatRepository.sendMessage(halaqohId, content).collect { result ->
                result.onSuccess { newMessage ->
                    _uiState.update { 
                        it.copy(messages = it.messages + newMessage) 
                    }
                }
                result.onFailure { error ->
                    _uiState.update { it.copy(error = error.message) }
                }
            }
        }
    }
    fun deleteMessage(messageId: Long, type: String) {
        viewModelScope.launch {
            chatRepository.deleteMessage(messageId, type).collect { result ->
                result.onSuccess {
                    if (type == "me" || type == "everyone") {
                        // Remove message for me or everyone (since it's now hard deleted)
                        _uiState.update { state ->
                            state.copy(messages = state.messages.filter { it.id != messageId })
                        }
                    }
                }
                result.onFailure { error ->
                    _uiState.update { it.copy(error = "Delete failed: ${error.message}") }
                }
            }
        }
    }
}
