package com.viblyhz.innertube.models.response

import com.viblyhz.innertube.models.Thumbnail
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Response model for YouTube.com WEB channel-scoped search using the /browse endpoint
 * (browseId = channelId, params = "EgZzZWFyY2g=").
 */
@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ChannelSearchResponse")
data class ChannelSearchResponse(
    @SerialName("contents")
    val contents: Contents? = null,
    @SerialName("continuationContents")
    val continuationContents: ContinuationContents? = null,
    @SerialName("onResponseReceivedActions")
    val onResponseReceivedActions: List<OnResponseReceivedAction>? = null,
) {
    // ── Shared item types ────────────────────────────────────────────────────

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.VideoRenderer")
    data class VideoRenderer(
        @SerialName("videoId")
        val videoId: String? = null,
        @SerialName("thumbnail")
        val thumbnail: ThumbnailContainer? = null,
        @SerialName("title")
        val title: Runs? = null,
        @SerialName("ownerText")
        val ownerText: Runs? = null,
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
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ThumbnailContainer")
        data class ThumbnailContainer(
            @SerialName("thumbnails")
            val thumbnails: List<Thumbnail>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Runs")
        data class Runs(
            @SerialName("runs")
            val runs: List<Run>? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Run")
            data class Run(
                @SerialName("text")
                val text: String? = null,
            )
        }

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SimpleText")
        data class SimpleText(
            @SerialName("simpleText")
            val simpleText: String? = null,
        )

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

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Item")
    data class Item(
        @SerialName("videoRenderer")
        val videoRenderer: VideoRenderer? = null,
    )

    // ── Section item types (sectionListRenderer path) ───────────────────────

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SectionContent")
    data class SectionContent(
        @SerialName("itemSectionRenderer")
        val itemSectionRenderer: ItemSectionRenderer? = null,
        @SerialName("continuationItemRenderer")
        val continuationItemRenderer: ContinuationItemRenderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ItemSectionRenderer")
        data class ItemSectionRenderer(
            @SerialName("contents")
            val contents: List<Item>? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationItemRenderer")
        data class ContinuationItemRenderer(
            @SerialName("continuationEndpoint")
            val continuationEndpoint: ContinuationEndpoint? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationEndpoint")
            data class ContinuationEndpoint(
                @SerialName("continuationCommand")
                val continuationCommand: ContinuationCommand? = null,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationCommand")
                data class ContinuationCommand(
                    @SerialName("token")
                    val token: String? = null,
                )
            }
        }
    }

    // ── Rich grid item types (richGridRenderer path) ─────────────────────────

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichItem")
    data class RichItem(
        @SerialName("richItemRenderer")
        val richItemRenderer: RichItemRenderer? = null,
        @SerialName("continuationItemRenderer")
        val continuationItemRenderer: SectionContent.ContinuationItemRenderer? = null,
        @SerialName("itemSectionRenderer")
        val itemSectionRenderer: SectionContent.ItemSectionRenderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichItemRenderer")
        data class RichItemRenderer(
            @SerialName("content")
            val content: RichItemContent? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichItemContent")
            data class RichItemContent(
                @SerialName("videoRenderer")
                val videoRenderer: VideoRenderer? = null,
            )
        }
    }

    // ── Initial-load structure ───────────────────────────────────────────────

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Contents")
    data class Contents(
        @SerialName("twoColumnBrowseResultsRenderer")
        val twoColumnBrowseResultsRenderer: TwoColumnBrowseResultsRenderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TwoColumnBrowseResultsRenderer")
        data class TwoColumnBrowseResultsRenderer(
            @SerialName("tabs")
            val tabs: List<Tab>? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Tab")
            data class Tab(
                @SerialName("tabRenderer")
                val tabRenderer: TabRenderer? = null,
                @SerialName("expandableTabRenderer")
                val expandableTabRenderer: TabRenderer? = null,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TabRenderer")
                data class TabRenderer(
                    @SerialName("selected")
                    val selected: Boolean? = null,
                    @SerialName("content")
                    val content: Content? = null,
                    @SerialName("endpoint")
                    val endpoint: TabEndpoint? = null,
                ) {
                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TabEndpoint")
                    data class TabEndpoint(
                        @SerialName("commandMetadata")
                        val commandMetadata: CommandMetadata? = null,
                    ) {
                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.CommandMetadata")
                        data class CommandMetadata(
                            @SerialName("webCommandMetadata")
                            val webCommandMetadata: WebCommandMetadata? = null,
                        ) {
                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.WebCommandMetadata")
                            data class WebCommandMetadata(
                                @SerialName("url")
                                val url: String? = null,
                            )
                        }
                    }

                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Content")
                    data class Content(
                        @SerialName("sectionListRenderer")
                        val sectionListRenderer: SectionListRenderer? = null,
                        @SerialName("richGridRenderer")
                        val richGridRenderer: RichGridRenderer? = null,
                    ) {
                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SectionListRenderer")
                        data class SectionListRenderer(
                            @SerialName("contents")
                            val contents: List<SectionContent>? = null,
                        )

                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.RichGridRenderer")
                        data class RichGridRenderer(
                            @SerialName("contents")
                            val contents: List<RichItem>? = null,
                        )
                    }
                }
            }
        }
    }

    // ── Continuation structure ───────────────────────────────────────────────

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationContents")
    data class ContinuationContents(
        @SerialName("sectionListContinuation")
        val sectionListContinuation: SectionListContinuation? = null,
        @SerialName("richGridContinuation")
        val richGridContinuation: RichGridContinuation? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SectionListContinuation")
        data class SectionListContinuation(
            @SerialName("contents")
            val contents: List<SectionContent>? = null,
            @SerialName("continuations")
            val continuations: List<Continuation>? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Continuation")
            data class Continuation(
                @SerialName("nextContinuationData")
                val nextContinuationData: NextContinuationData? = null,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.NextContinuationData")
                data class NextContinuationData(
                    @SerialName("continuation")
                    val continuation: String? = null,
                )
            }
        }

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
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AppendContinuationItemsAction")
        data class AppendContinuationItemsAction(
            @SerialName("continuationItems")
            val continuationItems: List<RichItem>? = null,
        )
    }
}
