package com.berkekucuk.mmaapp.presentation.screens.feed

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.berkekucuk.mmaapp.core.presentation.AppTheme
import com.berkekucuk.mmaapp.domain.model.FeedMediaType
import com.berkekucuk.mmaapp.domain.model.FeedPost
import com.berkekucuk.mmaapp.presentation.components.PlayBadge
import com.berkekucuk.mmaapp.presentation.components.appClickable
import com.berkekucuk.mmaapp.presentation.components.localizedTitle
import mmaapp.composeapp.generated.resources.Res
import mmaapp.composeapp.generated.resources.ic_x_logo
import org.jetbrains.compose.resources.vectorResource

@Composable
fun FeedPostItem(
    post: FeedPost,
    timeText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .appClickable(onClick = onClick)
                .padding(horizontal = 8.dp, vertical = 12.dp)
        ) {
            AuthorAvatar(
                avatarUrl = post.authorAvatarUrl,
                authorName = post.authorName,
            )
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                AuthorLine(
                    authorName = post.authorName,
                    authorUsername = post.authorUsername,
                    timeText = timeText,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = post.localizedTitle,
                    color = AppTheme.colors.textPrimary,
                    fontSize = 15.sp,
                    lineHeight = 20.sp,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis,
                )
                if (post.mediaType != FeedMediaType.NONE) {
                    Spacer(Modifier.height(10.dp))
                    PostMedia(
                        imageUrl = post.mediaUrl,
                        isVideo = post.mediaType == FeedMediaType.VIDEO,
                    )
                }
                Spacer(Modifier.height(10.dp))
                CommentCount(count = post.commentCount)
            }
        }
        HorizontalDivider(color = AppTheme.colors.dividerColor, thickness = 0.5.dp)
    }
}

@Composable
private fun AuthorAvatar(
    avatarUrl: String?,
    authorName: String,
) {
    Box(
        modifier = Modifier
            .size(AVATAR_SIZE)
            .clip(CircleShape)
            .background(AppTheme.colors.cardHeaderBackground),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = authorName.firstOrNull()?.uppercase().orEmpty(),
            color = AppTheme.colors.textSecondary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
        )
        if (avatarUrl != null) {
            AsyncImage(
                model = avatarUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun AuthorLine(
    authorName: String,
    authorUsername: String,
    timeText: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = authorName,
            color = AppTheme.colors.textPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false)
        )
        Text(
            text = " @$authorUsername · $timeText",
            color = AppTheme.colors.textSecondary,
            fontSize = 14.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = vectorResource(Res.drawable.ic_x_logo),
            contentDescription = "X",
            tint = AppTheme.colors.textPrimary,
            modifier = Modifier
                .padding(start = 8.dp)
                .size(14.dp)
        )
    }
}

@Composable
private fun PostMedia(
    imageUrl: String?,
    isVideo: Boolean,
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .clip(shape)
            .border(BorderStroke(0.5.dp, AppTheme.colors.cardBorder), shape)
            .background(AppTheme.colors.cardHeaderBackground),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        if (isVideo) {
            PlayBadge(contentDescription = AppTheme.strings.feed.playVideo)
        }
    }
}

@Composable
private fun CommentCount(count: Int) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.ChatBubbleOutline,
            contentDescription = AppTheme.strings.commentsTitle,
            tint = AppTheme.colors.textSecondary,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = count.toString(),
            color = AppTheme.colors.textSecondary,
            fontSize = 13.sp,
        )
    }
}

private val AVATAR_SIZE = 40.dp
