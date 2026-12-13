package com.smdecaro.feedsocialmedia.domain.model

/** Domain layer: a comment written by someone on a [Post]. */
data class Comment(
    val id: Int,
    val postId: Int,
    val name: String,
    val email: String,
    val body: String,
)
