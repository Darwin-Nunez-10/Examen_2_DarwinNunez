package com.moviles.paninitickets.ui.screens.login

import androidx.lifecycle.ViewModel
import com.moviles.paninitickets.core.UserMessages
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        if (email.trim().isBlank() || password.isBlank()) {
            _uiState.value = LoginUiState(errorMessage = UserMessages.Auth.EMPTY_FIELDS)
            return
        }

        _uiState.value = LoginUiState(isLoggedIn = true)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}
