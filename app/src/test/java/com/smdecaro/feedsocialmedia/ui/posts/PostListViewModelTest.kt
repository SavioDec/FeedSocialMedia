package com.smdecaro.feedsocialmedia.ui.posts

import app.cash.turbine.test
import com.smdecaro.feedsocialmedia.R
import com.smdecaro.feedsocialmedia.testutil.FakePostRepository
import com.smdecaro.feedsocialmedia.testutil.MainDispatcherRule
import com.smdecaro.feedsocialmedia.testutil.samplePost
import com.smdecaro.feedsocialmedia.ui.common.UiState
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test

class PostListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakePostRepository()

    private fun createViewModel() = PostListViewModel(repository)

    @Test
    fun `loads posts on creation`() = runTest {
        repository.posts = listOf(samplePost(1), samplePost(2))

        val viewModel = createViewModel()

        assertEquals(UiState.Success(repository.posts), viewModel.uiState.value)
    }

    @Test
    fun `empty list becomes the Empty state`() = runTest {
        repository.posts = emptyList()

        assertEquals(UiState.Empty, createViewModel().uiState.value)
    }

    @Test
    fun `failure becomes the Error state`() = runTest {
        repository.error = RuntimeException("boom")

        assertEquals(UiState.Error(R.string.error_generic), createViewModel().uiState.value)
    }

    @Test
    fun `retry goes through Loading and recovers from an error`() = runTest {
        repository.error = RuntimeException("boom")
        val viewModel = createViewModel()

        viewModel.uiState.test {
            assertEquals(UiState.Error(R.string.error_generic), awaitItem())

            repository.error = null
            repository.posts = listOf(samplePost())
            val gate = CompletableDeferred<Unit>().also { repository.gate = it }
            viewModel.loadPosts()

            assertEquals(UiState.Loading, awaitItem())
            gate.complete(Unit)
            assertEquals(UiState.Success(repository.posts), awaitItem())
        }
    }

    @Test
    fun `refresh keeps the current content and toggles isRefreshing`() = runTest {
        repository.posts = listOf(samplePost(1))
        val viewModel = createViewModel()
        repository.posts = listOf(samplePost(1), samplePost(2))

        viewModel.refresh()

        assertEquals(UiState.Success(repository.posts), viewModel.uiState.value)
        assertFalse(viewModel.isRefreshing.value)
        assertEquals(2, repository.getPostsCalls)
    }
}
