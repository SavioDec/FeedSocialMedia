package com.smdecaro.feedsocialmedia.data.remote.dto

import kotlinx.serialization.Serializable

/**
 * Data layer: the exact JSON shape returned by `GET posts` and `GET posts/{id}`.
 * DTOs (Data Transfer Objects) never leave the data layer; mappers convert them to domain models.
 */
@Serializable
data class PostDto(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String,
)
