package com.smdecaro.feedsocialmedia.ui.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import com.smdecaro.feedsocialmedia.R
import com.smdecaro.feedsocialmedia.domain.model.Post
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository
import com.smdecaro.feedsocialmedia.ui.common.UiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel of the post list screen. It depends only on the [PostRepository] interface
 * and exposes the screen state as a [StateFlow] that the UI collects.
 */
@HiltViewModel
class PostListViewModel @Inject constructor(
    private val repository: PostRepository,
) : ViewModel() {

    val uiState: StateFlow<UiState<List<Post>>>
        field = MutableStateFlow<UiState<List<Post>>>(UiState.Loading)

    /** True while a pull-to-refresh is running; the current list stays visible meanwhile. */
    val isRefreshing: StateFlow<Boolean>
        field = MutableStateFlow(false)

    private var fetchJob: Job? = null

    init {
        loadPosts()
    }

    /** Full load: shows the loading indicator. Used on start and by the "Try again" button. */
    fun loadPosts() = fetch(showLoading = true)

    /** Pull-to-refresh: keeps the current content on screen and shows the refresh indicator. */
    fun refresh() = fetch(showLoading = false)

    private fun fetch(showLoading: Boolean) {
        fetchJob?.cancel() // only one request at a time
        fetchJob = viewModelScope.launch {
            if (showLoading) uiState.value = UiState.Loading else isRefreshing.value = true
            uiState.value = try {
                val posts = repository.getPosts()
                if (posts.isEmpty()) UiState.Empty else UiState.Success(posts)
            } catch (e: CancellationException) {
                throw e // never swallow cancellation, or structured concurrency breaks
            } catch (_: Exception) {
                UiState.Error(R.string.error_generic)
            }
            isRefreshing.value = false
        }
    }
}
