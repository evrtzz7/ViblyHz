package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.SearchSuggestionsSectionRenderer")
data class SearchSuggestionsSectionRenderer(
    val contents: List<Content>,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
    data class Content(
        val searchSuggestionRenderer: SearchSuggestionRenderer?,
        val musicResponsiveListItemRenderer: MusicResponsiveListItemRenderer?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.SearchSuggestionRenderer")
        data class SearchSuggestionRenderer(
            val suggestion: Runs,
            val navigationEndpoint: NavigationEndpoint,
        )
    }
}
