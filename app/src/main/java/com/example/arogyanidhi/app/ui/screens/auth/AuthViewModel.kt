package com.arogyasnidhi.app.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arogyasnidhi.app.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow(AuthState())
    val loginState = _loginState.asStateFlow()

    private val _signupState = MutableStateFlow(AuthState())
    val signupState = _signupState.asStateFlow()

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _loginState.update { it.copy(error = "Please fill all fields") }
            return
        }
        viewModelScope.launch {
            _loginState.update { it.copy(isLoading = true, error = null) }
            val result = authRepository.login(email, password)
            result.fold(
                onSuccess = { _loginState.update { it.copy(isLoading = false, isSuccess = true) } },
                onFailure = { e -> _loginState.update { it.copy(isLoading = false, error = e.message ?: "Login failed") } }
            )
        }
    }

    fun signup(username: String, email: String, password: String) {
        viewModelScope.launch {
            _signupState.update { it.copy(isLoading = true, error = null) }
            val result = authRepository.signup(username, email, password)
            result.fold(
                onSuccess = { _signupState.update { it.copy(isLoading = false, isSuccess = true) } },
                onFailure = { e -> _signupState.update { it.copy(isLoading = false, error = e.message ?: "Signup failed") } }
            )
        }
    }
}