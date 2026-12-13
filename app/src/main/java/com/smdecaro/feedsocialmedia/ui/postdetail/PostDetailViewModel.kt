package com.smdecaro.feedsocialmedia.ui.postdetail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.smdecaro.feedsocialmedia.di.AppContainer
import com.smdecaro.feedsocialmedia.domain.model.PostDetail
import com.smdecaro.feedsocialmedia.domain.repository.PostRepository
import com.smdecaro.feedsocialmedia.ui.common.SuspendState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

/** ViewModel of the post detail screen. It loads a post and its comments through the repository. */
class PostDetailViewModel(private val repository: PostRepository) : ViewModel() {

    var state by mutableStateOf<SuspendState<PostDetail>>(SuspendState.Loading)
        private set

    fun loadPost(postId: Int) {
        viewModelScope.launch {
            state = SuspendState.Loading
            state = try {
                SuspendState.Success(repository.getPostDetail(postId))
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                SuspendState.Error("Something went wrong!")
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { PostDetailViewModel(AppContainer.postRepository) }
        }
    }
}
