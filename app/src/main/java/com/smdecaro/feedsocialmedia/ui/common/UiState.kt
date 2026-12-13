package com.smdecaro.feedsocialmedia.ui.common

import androidx.annotation.StringRes

/**
 * UI layer: the four states a screen that loads data can be in.
 * A ViewModel exposes one of these through a StateFlow and the screen simply renders it.
 * Error messages are string resource ids so the ViewModel never needs a Context
 * and the text is translated by the UI.
 */
sealed interface UiState<out T> {
    /** The first request is still running. */
    data object Loading : UiState<Nothing>

    /** The request worked and returned [data]. */
    data class Success<T>(val data: T) : UiState<T>

    /** The request failed; [messageRes] explains why in a user-friendly way. */
    data class Error(@StringRes val messageRes: Int) : UiState<Nothing>

    /** The request worked but there is nothing to show. */
    data object Empty : UiState<Nothing>
}
