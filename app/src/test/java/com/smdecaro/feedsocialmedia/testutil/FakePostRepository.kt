package com.smdecaro.feedsocialmedia.testutil

import com.smdecaro.feedsocialmedia.domain.model.Comment
import com.smdecaro.feedsocialmedia.domain.model.Post
import com.smdecaro.feedsocialmedia.domain.model.PostDetail
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository
import kotlinx.coroutines.CompletableDeferred

/**
 * In-memory [PostRepository] for tests. Set [posts] / [detail] for the happy path or
 * [error] to make every call fail. The call counters let tests check how often it was used.
 * Set [gate] to hold calls until the test completes it, which makes the Loading state observable.
 */
class FakePostRepository : PostRepository {
    var posts: List<Post> = emptyList()
    var detail: PostDetail = samplePostDetail()
    var error: Exception? = null
    var gate: CompletableDeferred<Unit>? = null

    var getPostsCalls = 0
        private set
    var getPostDetailCalls = 0
        private set

    override suspend fun getPosts(): List<Post> {
        getPostsCalls++
        gate?.await()
        error?.let { throw it }
        return posts
    }

    override suspend fun getPostDetail(postId: Int): PostDetail {
        getPostDetailCalls++
        gate?.await()
        error?.let { throw it }
        return detail
    }
}

fun samplePost(id: Int = 1) = Post(id = id, userId = 10, title = "Title $id", body = "Body $id")

fun sampleComment(id: Int = 1, postId: Int = 1) = Comment(
    id = id,
    postId = postId,
    name = "Comment $id",
    email = "user$id@example.com",
    body = "Comment body $id",
)

fun samplePostDetail(id: Int = 1) = PostDetail(
    post = samplePost(id),
    comments = listOf(sampleComment(1, id), sampleComment(2, id)),
)
