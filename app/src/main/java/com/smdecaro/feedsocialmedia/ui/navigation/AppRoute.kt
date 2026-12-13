package com.smdecaro.feedsocialmedia.ui.navigation

/** UI layer: every destination of the app. Navigation 3 keeps a back stack of these keys. */
sealed class AppRoute {
    data object Login : AppRoute()
    data object Home : AppRoute()
    data class PostDetail(val postId: Int) : AppRoute()
}
