package com.smdecaro.feedsocialmedia.ui.login

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/** Reasons the email field can be rejected. The UI translates each one into a message. */
enum class EmailError { Invalid }

/** Reasons the password field can be rejected. The UI translates each one into a message. */
enum class PasswordError { TooShort }

/** Everything the login screen needs to draw itself. */
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: EmailError? = null,
    val passwordError: PasswordError? = null,
)

/**
 * ViewModel for the login screen: holds the form state and validates the credentials.
 * It survives configuration changes and knows nothing about Compose or Android resources:
 * it reports *what* is wrong (an error enum) and the UI decides *how* to say it.
 */
@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    val uiState: StateFlow<LoginUiState>
        field = MutableStateFlow(LoginUiState()) // explicit backing field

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
     * Validates both fields, publishes the errors to the UI and
     * returns true only when the form is valid.
     */
    fun login(): Boolean {
        val current = uiState.value
        val emailError = if (current.email.contains('@')) null else EmailError.Invalid
        val passwordError =
            if (current.password.length >= MIN_PASSWORD_LENGTH) null else PasswordError.TooShort

        uiState.update {
            it.copy(emailError = emailError, passwordError = passwordError)
        }
        return emailError == null && passwordError == null
    }

    companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }
}
