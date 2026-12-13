package com.smdecaro.feedsocialmedia.domain.repository

import com.smdecaro.feedsocialmedia.domain.model.Post
import com.smdecaro.feedsocialmedia.domain.model.PostDetail

/**
 * Domain layer: the contract that ViewModels depend on.
 *
 * Only the interface lives here. The implementation lives in the data layer, so the
 * ViewModels never know where the data comes from (network, database, a fake in tests...).
 * Every function is main-safe and throws an exception when something goes wrong.
 */
interface PostRepository {
    /** Returns the whole post feed. */
    suspend fun getPosts(): List<Post>

    /** Returns the post with the given [postId] together with its comments. */
    suspend fun getPostDetail(postId: Int): PostDetail
}
