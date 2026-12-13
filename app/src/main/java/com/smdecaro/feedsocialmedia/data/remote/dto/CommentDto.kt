package com.smdecaro.feedsocialmedia.data.remote.dto

import kotlinx.serialization.Serializable

/** Data layer: the JSON shape returned by `GET posts/{id}/comments`. */
@Serializable
data class CommentDto(
    val id: Int,
    val postId: Int,
    val name: String,
    val email: String,
    val body: String,
)
