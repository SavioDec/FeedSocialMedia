package com.smdecaro.feedsocialmedia.data.remote

import com.smdecaro.feedsocialmedia.data.remote.dto.CommentDto
import com.smdecaro.feedsocialmedia.data.remote.dto.PostDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Data layer: the Retrofit description of the JSONPlaceholder REST API.
 * Retrofit generates the implementation at runtime from these annotations.
 * Suspend functions run off the main thread automatically, so callers need no dispatcher.
 */
interface JsonPlaceholderApi {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    @GET("posts/{id}")
    suspend fun getPost(@Path("id") id: Int): PostDto

    @GET("posts/{id}/comments")
    suspend fun getComments(@Path("id") postId: Int): List<CommentDto>
}
