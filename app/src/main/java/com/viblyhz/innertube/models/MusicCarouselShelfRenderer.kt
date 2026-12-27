package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.MusicCarouselShelfRenderer")
data class MusicCarouselShelfRenderer(
    val header: Header?,
    val contents: List<Content>,
    val itemSize: String,
    val numItemsPerColumn: Int?,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.Header")
    data class Header(
        val musicCarouselShelfBasicHeaderRenderer: MusicCarouselShelfBasicHeaderRenderer,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.MusicCarouselShelfBasicHeaderRenderer")
        data class MusicCarouselShelfBasicHeaderRenderer(
            val strapline: Runs?,
            val title: Runs,
            val thumbnail: ThumbnailRenderer?,
            val moreContentButton: Button?,
        )
    }

    @Serializable @SerialName("com.viblyhz.innertube.models.Content")
    data class Content(
        val musicTwoRowItemRenderer: MusicTwoRowItemRenderer?,
        val musicResponsiveListItemRenderer: MusicResponsiveListItemRenderer?,
        val musicMultiRowListItemRenderer: MusicMultiRowListItemRenderer?,
        val musicNavigationButtonRenderer: MusicNavigationButtonRenderer?, // navigation button in explore tab
    )
}
