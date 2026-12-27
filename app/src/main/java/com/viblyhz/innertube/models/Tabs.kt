package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.Tabs")
data class Tabs(
    val tabs: List<Tab>,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.Tab")
    data class Tab(
        val tabRenderer: TabRenderer,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.TabRenderer")
        data class TabRenderer(
            val title: String?,
            val content: Content?,
            val endpoint: NavigationEndpoint?,
        ) {
            @Serializable @SerialName("com.viblyhz.innertube.models.Content")
            data class Content(
                val sectionListRenderer: SectionListRenderer?,
                val musicQueueRenderer: MusicQueueRenderer?,
            )
        }
    }
}
