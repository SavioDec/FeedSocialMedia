package com.smdecaro.feedsocialmedia.data.mapper

import com.smdecaro.feedsocialmedia.data.remote.dto.CommentDto
import com.smdecaro.feedsocialmedia.data.remote.dto.PostDto
import com.smdecaro.feedsocialmedia.domain.model.Comment
import com.smdecaro.feedsocialmedia.domain.model.Post

/**
 * Data layer: mapping functions that turn DTOs into domain models.
 * Keeping them as small pure functions makes them trivial to unit test.
 */
fun PostDto.toDomain(): Post = Post(id = id, userId = userId, title = title, body = body)

fun CommentDto.toDomain(): Comment =
    Comment(id = id, postId = postId, name = name, email = email, body = body)
