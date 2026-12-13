package com.smdecaro.feedsocialmedia.data

import com.smdecaro.feedsocialmedia.data.remote.JsonPlaceholderApi
import com.smdecaro.feedsocialmedia.data.remote.dto.CommentDto
import com.smdecaro.feedsocialmedia.data.remote.dto.PostDto
import com.smdecaro.feedsocialmedia.data.repository.PostRepositoryImpl
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

class PostRepositoryImplTest {

    private class FakeApi : JsonPlaceholderApi {
        var commentsFail = false

        override suspend fun getPosts() = listOf(PostDto(1, 1, "t1", "b1"), PostDto(2, 1, "t2", "b2"))

        override suspend fun getPost(id: Int) = PostDto(id, 1, "t$id", "b$id")

        override suspend fun getComments(postId: Int): List<CommentDto> {
            if (commentsFail) throw IOException("no network")
            return listOf(CommentDto(1, postId, "n", "a@b.com", "c"))
        }
    }

    private val api = FakeApi()
    private val repository = PostRepositoryImpl(api)

    @Test
    fun `getPosts maps DTOs to domain models`() = runTest {
        assertEquals(listOf(1, 2), repository.getPosts().map { it.id })
    }

    @Test
    fun `getPostDetail combines the post and its comments`() = runTest {
        val detail = repository.getPostDetail(4)

        assertEquals(4, detail.post.id)
        assertEquals(listOf(4), detail.comments.map { it.postId })
    }

    @Test(expected = IOException::class)
    fun `getPostDetail fails when the comments request fails`() = runTest {
        api.commentsFail = true
        repository.getPostDetail(1)
    }
}
