package com.viblyhz.innertube.pages

import com.viblyhz.innertube.models.SongItem

data class PlaylistContinuationPage(
    val songs: List<SongItem>,
    val continuation: String?,
)
