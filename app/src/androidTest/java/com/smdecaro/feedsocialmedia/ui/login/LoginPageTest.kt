package com.smdecaro.feedsocialmedia.ui.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.smdecaro.feedsocialmedia.ui.theme.FeedSocialMediaTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI test of the login flow: fill the form, click Login and check what the user sees.
 * The screen gets a plain LoginViewModel, so the test needs neither Hilt nor the network.
 * Text is found by its English label, so the test must run on an English device.
 */
@RunWith(AndroidJUnit4::class)
class LoginPageTest {

    @get:Rule
    val composeRule = createComposeRule()

    private var loginSucceeded = 0

    private fun launchScreen() {
        val viewModel = LoginViewModel() // created outside setContent, as lint recommends
        composeRule.setContent {
            FeedSocialMediaTheme {
                LoginPage(onLoginSuccess = { loginSucceeded++ }, viewModel = viewModel)
            }
        }
    }

    @Test
    fun invalidEmail_showsErrorAndDoesNotNavigate() {
        launchScreen()

        composeRule.onNodeWithText("Email").performTextInput("not-an-email")
        composeRule.onNodeWithText("Password").performTextInput("123456")
        composeRule.onNodeWithText("Login").performClick()

        composeRule.onNodeWithText("Invalid email").assertIsDisplayed()
        assertEquals(0, loginSucceeded)
    }

    @Test
    fun shortPassword_showsError() {
        launchScreen()

        composeRule.onNodeWithText("Email").performTextInput("user@example.com")
        composeRule.onNodeWithText("Password").performTextInput("123")
        composeRule.onNodeWithText("Login").performClick()

        composeRule.onNodeWithText("Password must have at least 6 characters").assertIsDisplayed()
        assertEquals(0, loginSucceeded)
    }

    @Test
    fun validCredentials_callOnLoginSuccess() {
        launchScreen()

        composeRule.onNodeWithText("Email").performTextInput("user@example.com")
        composeRule.onNodeWithText("Password").performTextInput("123456")
        composeRule.onNodeWithText("Login").performClick()

        assertEquals(1, loginSucceeded)
    }
}
