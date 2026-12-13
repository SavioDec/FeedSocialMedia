package com.smdecaro.feedsocialmedia.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.smdecaro.feedsocialmedia.viewmodel.LoginViewModel


/**
 * UI layer: the login screen.
 *
 * It only renders the state exposed by the ViewModel and forwards user events to it.
 * When the ViewModel reports that the credentials are valid, [onLoginSuccess] tells the
 * navigation layer (MainActivity) to leave this screen.
 */
@Preview
@Composable
fun LoginPage(
    viewModel: LoginViewModel = viewModel(),
    onLoginSuccess: () -> Unit = {},
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
            .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            OutlinedTextField(
                value = state.email,
                // Method reference, equivalent to { viewModel.onEmailChange(it) }
                onValueChange = viewModel::onEmailChange,
                supportingText = {
                    state.emailErrorMessage?.let{
                        Text(it, color = Color.Red)
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email ),
                isError = state.emailErrorMessage != null
            )
            Spacer( modifier = Modifier.size(16.dp))
            OutlinedTextField(
                value = state.password,
                onValueChange = viewModel::onPasswordChange,
                supportingText = {
                    state.passwordErrorMessage?.let {
                        Text(it, color = Color.Red)
                    }
                },
                isError = state.passwordErrorMessage != null,
                visualTransformation = PasswordVisualTransformation('*')
            )
            Spacer( modifier = Modifier.size(8.dp))
            FilledTonalButton(onClick = {
                // login() validates the form and returns true only when every field is valid
                if (viewModel.login()) onLoginSuccess()
            }) {
                Text("Login")
            }
        }
    }
}
