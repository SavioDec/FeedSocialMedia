package com.smdecaro.feedsocialmedia.ui.postdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import com.smdecaro.feedsocialmedia.R
import com.smdecaro.feedsocialmedia.domain.model.PostDetail
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository
import com.smdecaro.feedsocialmedia.ui.common.UiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/** ViewModel of the post detail screen. It loads a post and its comments through the repository. */
@HiltViewModel
class PostDetailViewModel @Inject constructor(
    private val repository: PostRepository,
) : ViewModel() {

    val uiState: StateFlow<UiState<PostDetail>>
        field = MutableStateFlow<UiState<PostDetail>>(UiState.Loading)

    private var currentPostId: Int? = null

    /**
     * Called by the screen with the id taken from the navigation route.
     * It does nothing when that post is already loaded (or loading), for example after
     * a configuration change, so the screen does not flash the loading indicator again.
     */
    fun loadPost(postId: Int) {
        if (postId == currentPostId && uiState.value !is UiState.Error) return
        currentPostId = postId
        fetch(postId)
    }

    /** Used by the "Try again" button. */
    fun retry() {
        currentPostId?.let(::fetch)
    }

    private fun fetch(postId: Int) {
        viewModelScope.launch {
            uiState.value = UiState.Loading
            uiState.value = try {
                UiState.Success(repository.getPostDetail(postId))
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                UiState.Error(R.string.error_generic)
            }
        }
    }
}
