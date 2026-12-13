package com.smdecaro.feedsocialmedia.ui.login

import app.cash.turbine.test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LoginViewModelTest {

    private val viewModel = LoginViewModel()

    @Test
    fun `typing updates the state`() = kotlinx.coroutines.test.runTest {
        viewModel.uiState.test {
            assertEquals(LoginUiState(), awaitItem())

            viewModel.onEmailChange("a@b.com")
            assertEquals("a@b.com", awaitItem().email)

            viewModel.onPasswordChange("secret")
            assertEquals("secret", awaitItem().password)
        }
    }

    @Test
    fun `invalid email is rejected`() {
        viewModel.onEmailChange("not-an-email")
        viewModel.onPasswordChange("123456")

        assertFalse(viewModel.login())
        assertEquals(EmailError.Invalid, viewModel.uiState.value.emailError)
        assertNull(viewModel.uiState.value.passwordError)
    }

    @Test
    fun `short password is rejected`() {
        viewModel.onEmailChange("user@example.com")
        viewModel.onPasswordChange("12345")

        assertFalse(viewModel.login())
        assertNull(viewModel.uiState.value.emailError)
        assertEquals(PasswordError.TooShort, viewModel.uiState.value.passwordError)
    }

    @Test
    fun `empty form reports both errors`() {
        assertFalse(viewModel.login())
        assertEquals(EmailError.Invalid, viewModel.uiState.value.emailError)
        assertEquals(PasswordError.TooShort, viewModel.uiState.value.passwordError)
    }

    @Test
    fun `valid credentials succeed and clear previous errors`() {
        assertFalse(viewModel.login()) // produces errors first

        viewModel.onEmailChange("user@example.com")
        viewModel.onPasswordChange("123456")

        assertTrue(viewModel.login())
        assertNull(viewModel.uiState.value.emailError)
        assertNull(viewModel.uiState.value.passwordError)
    }
}
