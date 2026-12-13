package com.smdecaro.feedsocialmedia.ui.posts

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import androidx.lifecycle.viewModelScope
import com.smdecaro.feedsocialmedia.domain.model.Post
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository
import com.smdecaro.feedsocialmedia.ui.common.SuspendState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel of the post list screen. It depends only on the [PostRepository] interface
 * and exposes the screen state to the UI.
 */
@HiltViewModel
class PostListViewModel @Inject constructor(
    private val repository: PostRepository,
) : ViewModel() {
    var state by mutableStateOf<SuspendState<List<Post>>>(SuspendState.Loading)
        private set

    fun loadPosts() {
        viewModelScope.launch {
            state = SuspendState.Loading
            state = try {
                SuspendState.Success(repository.getPosts())
            } catch (e: CancellationException) {
                throw e // never swallow cancellation, or structured concurrency breaks
            } catch (_: Exception) {
                SuspendState.Error("Something went wrong!")
            }
        }
    }
}
