package com.smdecaro.feedsocialmedia.data.repository

import com.smdecaro.feedsocialmedia.data.mapper.toDomain
import com.smdecaro.feedsocialmedia.data.remote.JsonPlaceholderApi
import com.smdecaro.feedsocialmedia.domain.model.Post
import com.smdecaro.feedsocialmedia.domain.model.PostDetail
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

/**
 * Data layer: the [PostRepository] implementation that reads from the network.
 * It calls the API, maps the DTOs to domain models and hides every network detail.
 */
class PostRepositoryImpl @Inject constructor(
    private val api: JsonPlaceholderApi,
) : PostRepository {

    override suspend fun getPosts(): List<Post> = api.getPosts().map { it.toDomain() }

    override suspend fun getPostDetail(postId: Int): PostDetail = coroutineScope {
        // The two requests do not depend on each other, so they run in parallel.
        // If one fails, coroutineScope cancels the other and rethrows the exception.
        val post = async { api.getPost(postId) }
        val comments = async { api.getComments(postId) }
        PostDetail(
            post = post.await().toDomain(),
            comments = comments.await().map { it.toDomain() },
        )
    }
}
