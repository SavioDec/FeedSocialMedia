package com.smdecaro.feedsocialmedia.ui.common

/** UI layer: the states a screen goes through while loading remote data. */
sealed class SuspendState<out SuccessDataType> {
    data object Loading : SuspendState<Nothing>()
    data class Error(val errorMessage: String) : SuspendState<Nothing>()
    data class Success<out T>(val data: T) : SuspendState<T>()
}

