package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Continuation
import com.viblyhz.innertube.models.MusicResponsiveListItemRenderer
import com.viblyhz.innertube.models.Tabs
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.response.SearchResponse")
data class SearchResponse(
    val contents: Contents?,
    val continuationContents: ContinuationContents?,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.response.Contents")
    data class Contents(
        val tabbedSearchResultsRenderer: Tabs?,
    )

    @Serializable @SerialName("com.viblyhz.innertube.models.response.ContinuationContents")
    data class ContinuationContents(
        val musicShelfContinuation: MusicShelfContinuation? = null,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.response.MusicShelfContinuation")
        data class MusicShelfContinuation(
            val contents: List<Content>,
            val continuations: List<Continuation>?,
        ) {
            @Serializable @SerialName("com.viblyhz.innertube.models.response.Content")
            data class Content(
                val musicResponsiveListItemRenderer: MusicResponsiveListItemRenderer,
            )
        }
    }
}
