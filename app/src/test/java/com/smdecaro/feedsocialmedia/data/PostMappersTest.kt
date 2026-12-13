package com.smdecaro.feedsocialmedia.data

import com.smdecaro.feedsocialmedia.data.mapper.toDomain
import com.smdecaro.feedsocialmedia.data.remote.dto.CommentDto
import com.smdecaro.feedsocialmedia.data.remote.dto.PostDto
import com.smdecaro.feedsocialmedia.domain.model.Comment
import com.smdecaro.feedsocialmedia.domain.model.Post
import org.junit.Assert.assertEquals
import org.junit.Test

class PostMappersTest {

    @Test
    fun `PostDto maps every field to Post`() {
        val dto = PostDto(id = 3, userId = 9, title = "A title", body = "A body")

        assertEquals(Post(id = 3, userId = 9, title = "A title", body = "A body"), dto.toDomain())
    }

    @Test
    fun `CommentDto maps every field to Comment`() {
        val dto = CommentDto(id = 5, postId = 3, name = "Name", email = "a@b.com", body = "Text")

        assertEquals(
            Comment(id = 5, postId = 3, name = "Name", email = "a@b.com", body = "Text"),
            dto.toDomain(),
        )
    }

    @Test
    fun `a list of DTOs keeps its order`() {
        val dtos = listOf(PostDto(2, 1, "b", "b"), PostDto(1, 1, "a", "a"))

        assertEquals(listOf(2, 1), dtos.map { it.toDomain().id })
    }
}
