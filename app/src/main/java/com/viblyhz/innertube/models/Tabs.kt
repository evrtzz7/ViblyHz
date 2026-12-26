package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.Tabs")
data class Tabs(
    val tabs: List<Tab>,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Tab")
    data class Tab(
        val tabRenderer: TabRenderer,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.TabRenderer")
        data class TabRenderer(
            val title: String?,
            val content: Content?,
            val endpoint: NavigationEndpoint?,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
            data class Content(
                val sectionListRenderer: SectionListRenderer?,
                val musicQueueRenderer: MusicQueueRenderer?,
            )
        }
    }
}
