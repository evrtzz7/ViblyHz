package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.GridRenderer")
data class GridRenderer(
    val header: Header?,
    val items: List<Item>,
    val continuations: List<Continuation>?,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.Header")
    data class Header(
        val gridHeaderRenderer: GridHeaderRenderer,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.GridHeaderRenderer")
        data class GridHeaderRenderer(
            val title: Runs,
        )
    }

    @Serializable @SerialName("com.viblyhz.innertube.models.Item")
    data class Item(
        val musicNavigationButtonRenderer: MusicNavigationButtonRenderer?,
        val musicTwoRowItemRenderer: MusicTwoRowItemRenderer?,
    )
}
