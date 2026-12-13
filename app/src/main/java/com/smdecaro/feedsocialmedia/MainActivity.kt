package com.smdecaro.feedsocialmedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.smdecaro.feedsocialmedia.ui.login.LoginPage
import com.smdecaro.feedsocialmedia.ui.navigation.AppRoute
import com.smdecaro.feedsocialmedia.ui.postdetail.PostDetailPage
import com.smdecaro.feedsocialmedia.ui.posts.PostListPage
import com.smdecaro.feedsocialmedia.ui.theme.FeedSocialMediaTheme

/** Single Activity of the app. It owns the Navigation 3 back stack and maps each route to a screen. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            FeedSocialMediaTheme {
                val backStack = remember { mutableStateListOf<AppRoute>(AppRoute.Login) }

                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = { entry ->
                        when(entry) {
                           is AppRoute.Home -> NavEntry(entry) {
                               PostListPage(onPostClick = { post ->
                                    backStack.add(AppRoute.PostDetail(post.id))
                               })
                           }
                           is AppRoute.PostDetail -> NavEntry(entry) {
                               PostDetailPage(postId = entry.postId)
                           }
                            is AppRoute.Login -> NavEntry(entry){
                                LoginPage(onLoginSuccess = {
                                    // Replace the whole back stack so Back never returns to Login
                                    backStack.clear()
                                    backStack.add(AppRoute.Home)
                                })
                            }
                        }
                    }
                )
            }
        }
    }
}
