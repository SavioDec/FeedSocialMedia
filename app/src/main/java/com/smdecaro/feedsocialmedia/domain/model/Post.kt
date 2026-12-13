package com.smdecaro.feedsocialmedia.domain.model

/**
 * Domain layer: a post as the rest of the app understands it.
 *
 * Domain models are plain Kotlin classes. They know nothing about JSON, Retrofit or
 * Compose, which keeps the business rules independent from frameworks and easy to test.
 */
data class Post(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String,
)
