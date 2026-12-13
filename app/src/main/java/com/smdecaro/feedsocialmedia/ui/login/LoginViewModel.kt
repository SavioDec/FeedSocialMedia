package com.smdecaro.feedsocialmedia.ui.login

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/**
 * ViewModel for the login screen: holds the form state and validates the credentials.
 * It survives configuration changes and knows nothing about Compose.
 */
@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {
    data class UiState(
        val email: String = "",
        val password: String = "",
        val emailErrorMessage: String? = null,
        val passwordErrorMessage: String? = null,
    )

    val uiState: StateFlow<UiState>
        field = MutableStateFlow(UiState()) // explicit backing field

    fun onEmailChange(email: String) {
        uiState.update {
            it.copy(email = email)
        }
    }
    fun onPasswordChange(password: String) {
        uiState.update {
            it.copy(password = password)
        }
    }

    /**
     * Validates both fields, publishes the error messages to the UI and
     * returns true only when the form is valid.
     */
    fun login(): Boolean {
        val current = uiState.value
        val emailError = if (current.email.contains('@')) null else "Invalid email"
        val passwordError =
            if (current.password.length >= MIN_PASSWORD_LENGTH) null
            else "Password must have at least $MIN_PASSWORD_LENGTH characters"

        uiState.update {
            it.copy(emailErrorMessage = emailError, passwordErrorMessage = passwordError)
        }
        return emailError == null && passwordError == null
    }

    private companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }
}
