package com.smdecaro.feedsocialmedia.di

import com.smdecaro.feedsocialmedia.data.remote.RetrofitClient
import com.smdecaro.feedsocialmedia.data.repository.PostRepositoryImpl
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository

/**
 * Temporary hand-written "service locator" that wires the layers together.
 * It will be replaced by Hilt modules in the dependency injection step.
 */
object AppContainer {
    val postRepository: PostRepository by lazy { PostRepositoryImpl(RetrofitClient.api) }
}
