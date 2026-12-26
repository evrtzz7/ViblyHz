package com.viblyhz.innertube.pages

import com.viblyhz.innertube.models.YTItem

data class LibraryContinuationPage(
    val items: List<YTItem>,
    val continuation: String?,
)
