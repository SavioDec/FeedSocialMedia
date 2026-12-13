package com.smdecaro.feedsocialmedia.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smdecaro.feedsocialmedia.R
import com.smdecaro.feedsocialmedia.ui.theme.FeedSocialMediaTheme

/**
 * UI layer: the login screen.
 *
 * This "stateful" composable connects the screen to its ViewModel: it collects the state
 * and forwards events. When the ViewModel reports that the credentials are valid,
 * [onLoginSuccess] tells the navigation layer (MainActivity) to leave this screen.
 */
@Composable
fun LoginPage(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    LoginContent(
        state = state,
        onEmailChange = viewModel::onEmailChange, // method reference, same as { viewModel.onEmailChange(it) }
        onPasswordChange = viewModel::onPasswordChange,
        // login() validates the form and returns true only when every field is valid
        onLoginClick = { if (viewModel.login()) onLoginSuccess() },
    )
}

/** Stateless version of the screen: it only draws [state], which makes it easy to preview. */
@Composable
private fun LoginContent(
    state: LoginUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            OutlinedTextField(
                value = state.email,
                onValueChange = onEmailChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(stringResource(R.string.login_email_label)) },
                supportingText = {
                    state.emailError?.let { Text(stringResource(it.messageRes())) }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                isError = state.emailError != null,
            )
            OutlinedTextField(
                value = state.password,
                onValueChange = onPasswordChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(stringResource(R.string.login_password_label)) },
                supportingText = {
                    state.passwordError?.let {
                        Text(
                            stringResource(
                                R.string.login_error_password_too_short,
                                LoginViewModel.MIN_PASSWORD_LENGTH,
                            )
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                isError = state.passwordError != null,
                visualTransformation = PasswordVisualTransformation('*'),
            )
            FilledTonalButton(onClick = onLoginClick) {
                Text(stringResource(R.string.login_button))
            }
        }
    }
}

private fun EmailError.messageRes(): Int = when (this) {
    EmailError.Invalid -> R.string.login_error_invalid_email
}

@Preview(showBackground = true)
@Composable
private fun LoginContentPreview() {
    FeedSocialMediaTheme {
        LoginContent(
            state = LoginUiState(email = "someone", emailError = EmailError.Invalid),
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
        )
    }
}
