package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Response model for YouTube WEB channel videos/live tabs.
 *
 * YouTube currently returns channel grid items as lockupViewModel, while older
 * payloads may still contain videoRenderer.
 */
@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ChannelVideosResponse")
data class ChannelVideosResponse(
    @SerialName("header")
    val header: Header? = null,
    @SerialName("contents")
    val contents: Contents? = null,
    @SerialName("metadata")
    val metadata: Metadata? = null,
    @SerialName("continuationContents")
    val continuationContents: ContinuationContents? = null,
    @SerialName("onResponseReceivedActions")
    val onResponseReceivedActions: List<OnResponseReceivedAction>? = null,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Header")
    data class Header(
        @SerialName("pageHeaderRenderer")
        val pageHeaderRenderer: PageHeaderRenderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.PageHeaderRenderer")
        data class PageHeaderRenderer(
            @SerialName("content")
            val content: PageHeaderContent? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.PageHeaderContent")
        data class PageHeaderContent(
            @SerialName("pageHeaderViewModel")
            val pageHeaderViewModel: PageHeaderViewModel? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.PageHeaderViewModel")
        data class PageHeaderViewModel(
            @SerialName("metadata")
            val metadata: HeaderMetadata? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.HeaderMetadata")
        data class HeaderMetadata(
            @SerialName("contentMetadataViewModel")
            val contentMetadataViewModel: HeaderContentMetadata? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.HeaderContentMetadata")
        data class HeaderContentMetadata(
            @SerialName("metadataRows")
            val metadataRows: List<LockupViewModel.MetadataRow>? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Metadata")
    data class Metadata(
        @SerialName("channelMetadataRenderer")
        val channelMetadataRenderer: ChannelMetadataRenderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ChannelMetadataRenderer")
        data class ChannelMetadataRenderer(
            @SerialName("externalId")
            val externalId: String? = null,
            @SerialName("externalChannelId")
            val externalChannelId: String? = null,
            @SerialName("title")
            val title: String? = null,
            @SerialName("avatar")
            val avatar: ThumbnailContainer? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ThumbnailContainer")
    data class ThumbnailContainer(
        @SerialName("thumbnails")
        val thumbnails: List<ThumbnailItem>? = null,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ThumbnailItem")
    data class ThumbnailItem(
        @SerialName("url")
        val url: String? = null,
        @SerialName("width")
        val width: Int? = null,
        @SerialName("height")
        val height: Int? = null,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SimpleText")
    data class SimpleText(
        @SerialName("simpleText")
        val simpleText: String? = null,
        @SerialName("runs")
        val runs: List<Run>? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Run")
        data class Run(
            @SerialName("text")
            val text: String? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.VideoRenderer")
    data class VideoRenderer(
        @SerialName("videoId")
        val videoId: String? = null,
        @SerialName("thumbnail")
        val thumbnail: ThumbnailContainer? = null,
        @SerialName("title")
        val title: SimpleText? = null,
        @SerialName("publishedTimeText")
        val publishedTimeText: SimpleText? = null,
        @SerialName("viewCountText")
        val viewCountText: SimpleText? = null,
        @SerialName("lengthText")
        val lengthText: SimpleText? = null,
        @SerialName("channelThumbnailSupportedRenderers")
        val channelThumbnailSupportedRenderers: ChannelThumbnailSupportedRenderers? = null,
        @SerialName("avatarStackViewModel")
        val avatarStackViewModel: AvatarStackViewModel? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ChannelThumbnailSupportedRenderers")
        data class ChannelThumbnailSupportedRenderers(
            @SerialName("channelThumbnailWithLinkRenderer")
            val channelThumbnailWithLinkRenderer: ChannelThumbnailWithLinkRenderer? = null,
            @SerialName("avatarStackViewModel")
            val avatarStackViewModel: AvatarStackViewModel? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ChannelThumbnailWithLinkRenderer")
        data class ChannelThumbnailWithLinkRenderer(
            @SerialName("thumbnail")
            val thumbnail: ThumbnailContainer? = null,
            @SerialName("avatarStack")
            val avatarStack: AvatarStack? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AvatarStack")
            data class AvatarStack(
                @SerialName("avatarStackViewModel")
                val avatarStackViewModel: AvatarStackViewModel? = null,
            )
        }

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AvatarStackViewModel")
        data class AvatarStackViewModel(
            @SerialName("avatars")
            val avatars: List<Avatar>? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Avatar")
            data class Avatar(
                @SerialName("avatarViewModel")
                val avatarViewModel: AvatarViewModel? = null,
            )

            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AvatarViewModel")
            data class AvatarViewModel(
                @SerialName("image")
                val image: Image? = null,
            )

            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Image")
            data class Image(
                @SerialName("sources")
                val sources: List<Source>? = null,
            )

            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Source")
            data class Source(
                @SerialName("url")
                val url: String? = null,
                @SerialName("width")
                val width: Int? = null,
                @SerialName("height")
                val height: Int? = null,
            )
        }
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.LockupViewModel")
    data class LockupViewModel(
        @SerialName("contentId")
        val contentId: String? = null,
        @SerialName("metadata")
        val metadata: MetadataContainer? = null,
        @SerialName("contentImage")
        val contentImage: ContentImage? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MetadataContainer")
        data class MetadataContainer(
            @SerialName("lockupMetadataViewModel")
            val lockupMetadataViewModel: LockupMetadataViewModel? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.LockupMetadataViewModel")
        data class LockupMetadataViewModel(
            @SerialName("title")
            val title: TextContent? = null,
            @SerialName("metadata")
            val metadata: ContentMetadata? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TextContent")
        data class TextContent(
            @SerialName("content")
            val content: String? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContentMetadata")
        data class ContentMetadata(
            @SerialName("contentMetadataViewModel")
            val contentMetadataViewModel: ContentMetadataViewModel? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContentMetadataViewModel")
        data class ContentMetadataViewModel(
            @SerialName("metadataRows")
            val metadataRows: List<MetadataRow>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MetadataRow")
        data class MetadataRow(
            @SerialName("metadataParts")
            val metadataParts: List<MetadataPart>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MetadataPart")
        data class MetadataPart(
            @SerialName("text")
            val text: TextContent? = null,
            @SerialName("accessibilityLabel")
            val accessibilityLabel: String? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContentImage")
        data class ContentImage(
            @SerialName("thumbnailViewModel")
            val thumbnailViewModel: ThumbnailViewModel? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ThumbnailViewModel")
        data class ThumbnailViewModel(
            @SerialName("image")
            val image: Image? = null,
            @SerialName("overlays")
            val overlays: List<Overlay>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Image")
        data class Image(
            @SerialName("sources")
            val sources: List<ImageSource>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ImageSource")
        data class ImageSource(
            @SerialName("url")
            val url: String? = null,
            @SerialName("width")
            val width: Int? = null,
            @SerialName("height")
            val height: Int? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Overlay")
        data class Overlay(
            @SerialName("thumbnailBottomOverlayViewModel")
            val thumbnailBottomOverlayViewModel: ThumbnailBottomOverlayViewModel? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ThumbnailBottomOverlayViewModel")
        data class ThumbnailBottomOverlayViewModel(
            @SerialName("badges")
            val badges: List<Badge>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Badge")
        data class Badge(
            @SerialName("thumbnailBadgeViewModel")
            val thumbnailBadgeViewModel: ThumbnailBadgeViewModel? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ThumbnailBadgeViewModel")
        data class ThumbnailBadgeViewModel(
            @SerialName("text")
            val text: String? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichItem")
    data class RichItem(
        @SerialName("richItemRenderer")
        val richItemRenderer: RichItemRenderer? = null,
        @SerialName("continuationItemRenderer")
        val continuationItemRenderer: ContinuationItemRenderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichItemRenderer")
        data class RichItemRenderer(
            @SerialName("content")
            val content: RichItemContent? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichItemContent")
        data class RichItemContent(
            @SerialName("lockupViewModel")
            val lockupViewModel: LockupViewModel? = null,
            @SerialName("videoRenderer")
            val videoRenderer: VideoRenderer? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationItemRenderer")
    data class ContinuationItemRenderer(
        @SerialName("continuationEndpoint")
        val continuationEndpoint: ContinuationEndpoint? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationEndpoint")
        data class ContinuationEndpoint(
            @SerialName("continuationCommand")
            val continuationCommand: ContinuationCommand? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationCommand")
        data class ContinuationCommand(
            @SerialName("token")
            val token: String? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Contents")
    data class Contents(
        @SerialName("twoColumnBrowseResultsRenderer")
        val twoColumnBrowseResultsRenderer: TwoColumnBrowseResultsRenderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TwoColumnBrowseResultsRenderer")
        data class TwoColumnBrowseResultsRenderer(
            @SerialName("tabs")
            val tabs: List<Tab>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Tab")
        data class Tab(
            @SerialName("tabRenderer")
            val tabRenderer: TabRenderer? = null,
            @SerialName("expandableTabRenderer")
            val expandableTabRenderer: TabRenderer? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TabRenderer")
        data class TabRenderer(
            @SerialName("selected")
            val selected: Boolean? = null,
            @SerialName("title")
            val title: String? = null,
            @SerialName("content")
            val content: Content? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Content")
        data class Content(
            @SerialName("richGridRenderer")
            val richGridRenderer: RichGridRenderer? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichGridRenderer")
        data class RichGridRenderer(
            @SerialName("contents")
            val contents: List<RichItem>? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationContents")
    data class ContinuationContents(
        @SerialName("richGridContinuation")
        val richGridContinuation: RichGridContinuation? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichGridContinuation")
        data class RichGridContinuation(
            @SerialName("contents")
            val contents: List<RichItem>? = null,
        )
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.OnResponseReceivedAction")
    data class OnResponseReceivedAction(
        @SerialName("appendContinuationItemsAction")
        val appendContinuationItemsAction: AppendContinuationItemsAction? = null,
        /**
         * How a *sort switch* comes back, as opposed to a page append: picking Popular or Oldest
         * replaces the grid rather than extending it. Without this the tab parses to zero videos.
         *
         * YouTube sends two of these — one holding the re-rendered chip bar, one holding the items —
         * so callers must read every action rather than the first.
         */
        @SerialName("reloadContinuationItemsCommand")
        val reloadContinuationItemsCommand: ReloadContinuationItemsCommand? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AppendContinuationItemsAction")
        data class AppendContinuationItemsAction(
            @SerialName("continuationItems")
            val continuationItems: List<RichItem>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ReloadContinuationItemsCommand")
        data class ReloadContinuationItemsCommand(
            @SerialName("continuationItems")
            val continuationItems: List<RichItem>? = null,
        )
    }
}

internal fun ChannelVideosResponse.channelVideoCountText(): String? {
    val metadataRows =
        header
            ?.pageHeaderRenderer
            ?.content
            ?.pageHeaderViewModel
            ?.metadata
            ?.contentMetadataViewModel
            ?.metadataRows
            .orEmpty()
    val statsRow = metadataRows.firstOrNull { it.metadataParts.orEmpty().size > 1 } ?: return null
    return statsRow.metadataParts
        ?.lastOrNull()
        ?.text
        ?.content
        ?.trim()
        ?.takeIf(String::isNotEmpty)
}
