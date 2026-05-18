package com.arogyasnidhi.app.ui.screens.assistant

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arogyasnidhi.app.domain.model.ChatMessage
import com.arogyasnidhi.app.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class AIAssistantViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun sendMessage(content: String) {
        val userMessage = ChatMessage(
            id = UUID.randomUUID().toString(),
            content = content,
            isFromUser = true,
            timestamp = System.currentTimeMillis()
        )
        _messages.update { it + userMessage }
        _isLoading.value = true

        viewModelScope.launch {
            val response = chatRepository.sendMessage(content, _messages.value)
            val aiMessage = ChatMessage(
                id = UUID.randomUUID().toString(),
                content = response,
                isFromUser = false,
                timestamp = System.currentTimeMillis()
            )
            _messages.update { it + aiMessage }
            _isLoading.value = false
        }
    }
}