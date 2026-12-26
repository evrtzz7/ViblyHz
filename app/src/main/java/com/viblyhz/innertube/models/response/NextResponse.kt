package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.NavigationEndpoint
import com.viblyhz.innertube.models.PlaylistPanelRenderer
import com.viblyhz.innertube.models.Tabs
import com.viblyhz.innertube.models.YouTubeDataPage
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.NextResponse")
data class NextResponse(
    val contents: Contents,
    val continuationContents: ContinuationContents?,
    val currentVideoEndpoint: NavigationEndpoint?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Contents")
    data class Contents(
        val singleColumnMusicWatchNextResultsRenderer: SingleColumnMusicWatchNextResultsRenderer?,
        val twoColumnWatchNextResults: YouTubeDataPage.Contents.TwoColumnWatchNextResults?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SingleColumnMusicWatchNextResultsRenderer")
        data class SingleColumnMusicWatchNextResultsRenderer(
            val tabbedRenderer: TabbedRenderer?,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TabbedRenderer")
            data class TabbedRenderer(
                val watchNextTabbedResultsRenderer: WatchNextTabbedResultsRenderer?,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.WatchNextTabbedResultsRenderer")
                data class WatchNextTabbedResultsRenderer(
                    val tabs: List<Tabs.Tab>,
                )
            }
        }
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationContents")
    data class ContinuationContents(
        val playlistPanelContinuation: PlaylistPanelRenderer,
    )
}
