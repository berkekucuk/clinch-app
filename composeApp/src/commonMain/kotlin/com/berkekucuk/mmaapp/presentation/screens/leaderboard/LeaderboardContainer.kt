package com.berkekucuk.mmaapp.presentation.screens.leaderboard

import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.foundation.layout.Column
import com.berkekucuk.mmaapp.core.presentation.AppTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.berkekucuk.mmaapp.domain.model.User
import com.berkekucuk.mmaapp.presentation.components.ListContainer
import com.berkekucuk.mmaapp.presentation.components.PaginationControls
import com.berkekucuk.mmaapp.presentation.screens.ranking_detail.RankedFighterRow

@Composable
fun LeaderboardContainer(
    isOverall: Boolean,
    leaderboard: List<User>,
    isRefreshing: Boolean,
    currentPage: Int,
    canGoNext: Boolean,
    currentUserId: String?,
    listState: LazyListState,
    onAction: (LeaderboardUiAction) -> Unit,
    navBarBottomPadding: Dp,
) {
    ListContainer(
        isRefreshing = isRefreshing,
        onRefresh = { onAction(LeaderboardUiAction.OnRefresh) },
        listState = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 8.dp),
        verticalSpacing = 0.dp,
        extraBottomPadding = navBarBottomPadding,
    ) {
        if (leaderboard.isEmpty()) {
            item {
                Box(modifier = Modifier.fillParentMaxSize()) {
                    if (isOverall && (currentPage > 0 || canGoNext)) {
                        PaginationControls(
                            currentPage = currentPage,
                            canGoNext = canGoNext,
                            isRefreshing = isRefreshing,
                            onNextPage = { onAction(LeaderboardUiAction.OnNextPage) },
                            onPreviousPage = { onAction(LeaderboardUiAction.OnPreviousPage) },
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }
            }
        } else {
            itemsIndexed(
                items = leaderboard,
                key = { _, user -> user.id },
                contentType = { _, _ -> "LeaderboardRow" }
            ) { index, user ->
                val rowShape = when {
                    leaderboard.size == 1 -> RoundedCornerShape(16.dp)
                    index == 0 -> RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                    index == leaderboard.lastIndex -> RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                    else -> RectangleShape
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(rowShape)
                        .background(AppTheme.colors.fightItemBackground)
                ) {
                    val isCurrentUser = user.id == currentUserId
                    val pageMultiplier = if (isOverall) currentPage else 0
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(if (isCurrentUser) Modifier.background(AppTheme.colors.winnerFrame.copy(alpha = 0.15f)) else Modifier)
                            .padding(horizontal = 12.dp)
                    ) {
                        RankedFighterRow(
                            rankNumber = (pageMultiplier * LeaderboardViewModel.PAGE_SIZE) + index + 1,
                            name = if (user.isBlocked) AppTheme.strings.blockedUser else user.fullName ?: user.username ?: "Unknown",
                            record = if (user.isBlocked) "" else user.username?.let { "@$it" } ?: "",
                            imageUrl = user.avatarUrl ?: "",
                            countryCode = null,
                            trailingContent = {
                                Column(
                                    horizontalAlignment = Alignment.End,
                                    modifier = Modifier.padding(end = 4.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = user.points.toString(),
                                            color = AppTheme.colors.winnerFrame,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Icon(
                                            imageVector = Icons.Default.EmojiEvents,
                                            contentDescription = null,
                                            tint = AppTheme.colors.winnerFrame,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    val accuracyPercent = user.accuracyPercent
                                    if (accuracyPercent != null) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.TrackChanges,
                                                contentDescription = null,
                                                tint = AppTheme.colors.textSecondary,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Spacer(Modifier.width(3.dp))
                                            Text(
                                                text = AppTheme.strings.percentValue(accuracyPercent),
                                                color = AppTheme.colors.textSecondary,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }
                            },
                            onFighterClicked = { onAction(LeaderboardUiAction.OnUserClicked(user.id)) }
                        )

                        if (index < leaderboard.lastIndex) {
                            HorizontalDivider(
                                color = AppTheme.colors.dividerColor,
                                thickness = 0.8.dp,
                            )
                        }
                    }
                }
            }

            if (isOverall) {
                item(key = "pagination_controls") {
                    PaginationControls(
                        currentPage = currentPage,
                        canGoNext = canGoNext,
                        isRefreshing = isRefreshing,
                        onNextPage = { onAction(LeaderboardUiAction.OnNextPage) },
                        onPreviousPage = { onAction(LeaderboardUiAction.OnPreviousPage) }
                    )
                }
            }
        }
    }
}
