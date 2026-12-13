package com.smdecaro.feedsocialmedia.di

import com.smdecaro.feedsocialmedia.data.repository.PostRepositoryImpl
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dependency injection: binds the domain interface to its data-layer implementation.
 * ViewModels ask for a [PostRepository]; Hilt hands them a [PostRepositoryImpl].
 * In tests the binding can be swapped for a fake without touching any ViewModel.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPostRepository(impl: PostRepositoryImpl): PostRepository
}
