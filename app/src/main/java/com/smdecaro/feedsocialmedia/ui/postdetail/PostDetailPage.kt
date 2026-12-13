package com.smdecaro.feedsocialmedia.ui.postdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Badge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smdecaro.feedsocialmedia.R
import com.smdecaro.feedsocialmedia.domain.model.Comment
import com.smdecaro.feedsocialmedia.domain.model.PostDetail
import com.smdecaro.feedsocialmedia.ui.common.EmptyContent
import com.smdecaro.feedsocialmedia.ui.common.ErrorContent
import com.smdecaro.feedsocialmedia.ui.common.LoadingContent
import com.smdecaro.feedsocialmedia.ui.common.UiState

/** UI layer: the post detail screen. It connects the ViewModel state to [PostDetailContent]. */
@Composable
fun PostDetailPage(
    postId: Int,
    onBack: () -> Unit,
    viewModel: PostDetailViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(postId) {
        viewModel.loadPost(postId)
    }

    PostDetailContent(state = state, onBack = onBack, onRetry = viewModel::retry)
}

/** Stateless screen: a top bar with a back button and the post with its comment thread. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PostDetailContent(
    state: UiState<PostDetail>,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.post_detail_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painterResource(R.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.navigate_back),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (state) {
                is UiState.Loading -> LoadingContent()
                is UiState.Error -> ErrorContent(state.messageRes, onRetry)
                is UiState.Empty -> EmptyContent(R.string.comments_empty)
                is UiState.Success -> PostDetailBody(state.data)
            }
        }
    }
}

@Composable
private fun PostDetailBody(detail: PostDetail) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            OutlinedCard(Modifier.fillMaxWidth()) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Badge { Text(stringResource(R.string.post_badge, detail.post.id)) }
                    Text(detail.post.title, style = MaterialTheme.typography.titleLarge)
                    Text(detail.post.body)
                }
            }
        }
        item {
            Text(
                pluralStringResource(
                    R.plurals.comments_count,
                    detail.comments.size,
                    detail.comments.size,
                ),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
        if (detail.comments.isEmpty()) {
            item { Text(stringResource(R.string.comments_empty)) }
        }
        items(detail.comments, key = { it.id }) { comment ->
            CommentCard(comment)
        }
    }
}

@Composable
private fun CommentCard(comment: Comment) {
    OutlinedCard(Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            InitialsAvatar(comment.email)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(comment.name, style = MaterialTheme.typography.titleSmall)
                Text(
                    comment.email,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(comment.body, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

/** A circle with the initials of the commenter's email, e.g. "jane.doe@x.com" shows "JD". */
@Composable
private fun InitialsAvatar(email: String) {
    Box(
        Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            emailInitials(email),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

/**
 * Builds up to two uppercase initials from the part of the email before the "@".
 * "jane.doe@x.com" -> "JD", "eliseo@x.com" -> "EL", "" -> "?".
 */
internal fun emailInitials(email: String): String {
    val parts = email.substringBefore('@')
        .split('.', '_', '-')
        .filter { it.isNotBlank() }
    val initials = when {
        parts.size >= 2 -> "${parts[0].first()}${parts[1].first()}"
        parts.size == 1 -> parts[0].take(2)
        else -> ""
    }
    return initials.uppercase().ifEmpty { "?" }
}
