package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.SearchSuggestionsSectionRenderer
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.GetSearchSuggestionsResponse")
data class GetSearchSuggestionsResponse(
    val contents: List<Content>?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Content")
    data class Content(
        val searchSuggestionsSectionRenderer: SearchSuggestionsSectionRenderer? = null,
    )
}
