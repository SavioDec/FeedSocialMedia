package com.smdecaro.feedsocialmedia.domain.model

/** Domain layer: everything the detail screen needs, a [Post] together with its [Comment]s. */
data class PostDetail(
    val post: Post,
    val comments: List<Comment>,
)
