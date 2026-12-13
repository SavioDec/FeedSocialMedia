package com.smdecaro.feedsocialmedia.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smdecaro.feedsocialmedia.SuspendState
import com.smdecaro.feedsocialmedia.jsonplaceholder.JSONPlaceholder
import com.smdecaro.feedsocialmedia.ui.composables.PostListItem
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import java.util.concurrent.TimeUnit

class PostListPageViewModel: ViewModel() {
    var state by mutableStateOf<SuspendState<List<PostListItem>>>(SuspendState.Loading)
        private set

    fun downloadPosts() {
        viewModelScope.launch {
            state = SuspendState.Loading
            state = try {
                SuspendState.Success(
                    RetrofitClient.api.listPost().map { it.toPostListItem() }
                )
            } catch (_: Exception) {
                SuspendState.Error("Algo deu errado!")
            }
        }
    }

}


interface JSONPlaceHolderApi {
    @GET("posts")
    suspend fun listPost(): List<JSONPlaceholder.PostListItem>
}

object RetrofitClient {
    private val json = Json { ignoreUnknownKeys = true}
    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .build()

    val api : JSONPlaceHolderApi = Retrofit.Builder()
        .client(okHttpClient)
        .baseUrl("https://jsonplaceholder.typicode.com")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(JSONPlaceHolderApi::class.java)
}