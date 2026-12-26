package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Button
import com.viblyhz.innertube.models.Continuation
import com.viblyhz.innertube.models.GridRenderer
import com.viblyhz.innertube.models.Menu
import com.viblyhz.innertube.models.MusicDetailHeaderRenderer
import com.viblyhz.innertube.models.MusicEditablePlaylistDetailHeaderRenderer
import com.viblyhz.innertube.models.MusicShelfRenderer
import com.viblyhz.innertube.models.ResponseContext
import com.viblyhz.innertube.models.Runs
import com.viblyhz.innertube.models.SectionListRenderer
import com.viblyhz.innertube.models.SubscriptionButton
import com.viblyhz.innertube.models.Tabs
import com.viblyhz.innertube.models.ThumbnailRenderer
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.BrowseResponse")
data class BrowseResponse(
    val contents: Contents?,
    val continuationContents: ContinuationContents?,
    val onResponseReceivedActions: List<ResponseAction>?,
    val header: Header?,
    val microformat: Microformat?,
    val responseContext: ResponseContext,
    val background: ThumbnailRenderer?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Contents")
    data class Contents(
        val singleColumnBrowseResultsRenderer: Tabs?,
        val sectionListRenderer: SectionListRenderer?,
        val twoColumnBrowseResultsRenderer: TwoColumnBrowseResultsRenderer?,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TwoColumnBrowseResultsRenderer")
    data class TwoColumnBrowseResultsRenderer(
        val tabs: List<Tabs.Tab?>?,
        val secondaryContents: SecondaryContents?,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SecondaryContents")
    data class SecondaryContents(
        val sectionListRenderer: SectionListRenderer?,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationContents")
    data class ContinuationContents(
        val sectionListContinuation: SectionListContinuation?,
        val musicPlaylistShelfContinuation: MusicPlaylistShelfContinuation?,
        val gridContinuation: GridContinuation?,
        val musicShelfContinuation: MusicShelfRenderer?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SectionListContinuation")
        data class SectionListContinuation(
            val contents: List<SectionListRenderer.Content>,
            val continuations: List<Continuation>?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MusicPlaylistShelfContinuation")
        data class MusicPlaylistShelfContinuation(
            val contents: List<MusicShelfRenderer.Content>,
            val continuations: List<Continuation>?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.GridContinuation")
        data class GridContinuation(
            val items: List<GridRenderer.Item>,
            val continuations: List<Continuation>?,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ResponseAction")
    data class ResponseAction(
        val appendContinuationItemsAction: ContinuationItems?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationItems")
        data class ContinuationItems(
            val continuationItems: List<MusicShelfRenderer.Content>?,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Header")
    data class Header(
        val musicImmersiveHeaderRenderer: MusicImmersiveHeaderRenderer?,
        val musicDetailHeaderRenderer: MusicDetailHeaderRenderer?,
        val musicEditablePlaylistDetailHeaderRenderer: MusicEditablePlaylistDetailHeaderRenderer?,
        val musicVisualHeaderRenderer: MusicVisualHeaderRenderer?,
        val musicHeaderRenderer: MusicHeaderRenderer?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MusicImmersiveHeaderRenderer")
        data class MusicImmersiveHeaderRenderer(
            val title: Runs,
            val description: Runs?,
            val thumbnail: ThumbnailRenderer?,
            val playButton: Button?,
            val startRadioButton: Button?,
            val subscriptionButton: SubscriptionButton?,
            val menu: Menu,
            val monthlyListenerCount: Runs? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MusicVisualHeaderRenderer")
        data class MusicVisualHeaderRenderer(
            val title: Runs,
            val foregroundThumbnail: ThumbnailRenderer,
            val thumbnail: ThumbnailRenderer?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Buttons")
        data class Buttons(
            val menuRenderer: Menu.MenuRenderer?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MusicHeaderRenderer")
        data class MusicHeaderRenderer(
            val buttons: List<Buttons>?,
            val title: Runs?,
            val thumbnail: MusicThumbnailRenderer?,
            val subtitle: Runs?,
            val secondSubtitle: Runs?,
            val straplineTextOne: Runs?,
            val straplineThumbnail: MusicThumbnailRenderer?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MusicThumbnail")
        data class MusicThumbnail(
            val url: String?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MusicThumbnailRenderer")
        data class MusicThumbnailRenderer(
            val musicThumbnailRenderer: MusicThumbnailRenderer,
            val thumbnails: List<MusicThumbnail>?,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Microformat")
    data class Microformat(
        val microformatDataRenderer: MicroformatDataRenderer?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MicroformatDataRenderer")
        data class MicroformatDataRenderer(
            val urlCanonical: String?,
        )
    }
}
