package com.viblyhz.ui.screens.home

import com.viblyhz.data.local.VideoHistoryEntry
import com.viblyhz.data.model.Video

data class HomeUiState(
    val videos: List<Video> = emptyList(),
    val shorts: List<Video> = emptyList(),
    val continueWatchingVideos: List<VideoHistoryEntry> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val isRefreshing: Boolean = false,
    val hasMorePages: Boolean = true,
    /** The last load-more found nothing because its requests failed; the feed stays open for a retry. */
    val loadMoreFailed: Boolean = false,
    val error: String? = null,
    val isViblyHzFeed: Boolean = false,
    val lastRefreshTime: Long = 0L,
    /** Why each card is on Home; channel memory cards also say so under their title. */
    val origins: Map<String, HomeCardOrigin> = emptyMap(),
    /** "Read watched titles" is on, which a search card's Details says. */
    val readsTitles: Boolean = false,
    /** The new feed held back while the cached one is on screen at launch (#1447). */
    val pendingFeed: HomePendingFeed? = null,
)
