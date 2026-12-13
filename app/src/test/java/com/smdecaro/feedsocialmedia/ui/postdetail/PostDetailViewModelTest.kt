package com.smdecaro.feedsocialmedia.ui.postdetail

import app.cash.turbine.test
import com.smdecaro.feedsocialmedia.R
import com.smdecaro.feedsocialmedia.testutil.FakePostRepository
import com.smdecaro.feedsocialmedia.testutil.MainDispatcherRule
import com.smdecaro.feedsocialmedia.testutil.samplePostDetail
import com.smdecaro.feedsocialmedia.ui.common.UiState
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class PostDetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakePostRepository()
    private val viewModel = PostDetailViewModel(repository)

    @Test
    fun `starts in Loading before a post is requested`() {
        assertEquals(UiState.Loading, viewModel.uiState.value)
    }

    @Test
    fun `loadPost exposes the post and its comments`() = runTest {
        repository.detail = samplePostDetail(id = 7)

        viewModel.loadPost(7)

        assertEquals(UiState.Success(repository.detail), viewModel.uiState.value)
    }

    @Test
    fun `failure becomes the Error state`() = runTest {
        repository.error = RuntimeException("boom")

        viewModel.loadPost(1)

        assertEquals(UiState.Error(R.string.error_generic), viewModel.uiState.value)
    }

    @Test
    fun `retry recovers after an error`() = runTest {
        repository.error = RuntimeException("boom")
        viewModel.loadPost(1)

        viewModel.uiState.test {
            assertEquals(UiState.Error(R.string.error_generic), awaitItem())

            repository.error = null
            val gate = CompletableDeferred<Unit>().also { repository.gate = it }
            viewModel.retry()

            assertEquals(UiState.Loading, awaitItem())
            gate.complete(Unit)
            assertEquals(UiState.Success(repository.detail), awaitItem())
        }
    }

    @Test
    fun `asking for the same post again does not reload it`() = runTest {
        viewModel.loadPost(1)
        viewModel.loadPost(1)

        assertEquals(1, repository.getPostDetailCalls)
    }

    @Test
    fun `asking for a different post loads it`() = runTest {
        viewModel.loadPost(1)
        viewModel.loadPost(2)

        assertEquals(2, repository.getPostDetailCalls)
    }
}
