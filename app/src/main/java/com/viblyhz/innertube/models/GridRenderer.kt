package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.GridRenderer")
data class GridRenderer(
    val header: Header?,
    val items: List<Item>,
    val continuations: List<Continuation>?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Header")
    data class Header(
        val gridHeaderRenderer: GridHeaderRenderer,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.GridHeaderRenderer")
        data class GridHeaderRenderer(
            val title: Runs,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Item")
    data class Item(
        val musicNavigationButtonRenderer: MusicNavigationButtonRenderer?,
        val musicTwoRowItemRenderer: MusicTwoRowItemRenderer?,
    )
}
