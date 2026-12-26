package com.viblyhz.innertube.pages

import com.viblyhz.innertube.models.YTItem

data class ArtistItemsContinuationPage(
    val items: List<YTItem>,
    val continuation: String?,
)
