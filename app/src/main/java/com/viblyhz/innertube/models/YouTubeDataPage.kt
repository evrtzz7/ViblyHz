package com.viblyhz.innertube.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.YouTubeDataPage")
data class YouTubeDataPage(
    @SerialName("contents")
    val contents: Contents? = null,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Contents")
    data class Contents(
        @SerialName("twoColumnWatchNextResults")
        val twoColumnWatchNextResults: TwoColumnWatchNextResults? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.TwoColumnWatchNextResults")
        data class TwoColumnWatchNextResults(
            @SerialName("results")
            val results: Results? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.Results")
            data class Results(
                @SerialName("results")
                val results: Results? = null,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.Results")
                data class Results(
                    @SerialName("contents")
                    val content: List<Content?>? = null,
                ) {
                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
                    data class Content(
                        @SerialName("videoPrimaryInfoRenderer")
                        val videoPrimaryInfoRenderer: VideoPrimaryInfoRenderer? = null,
                        @SerialName("videoSecondaryInfoRenderer")
                        val videoSecondaryInfoRenderer: VideoSecondaryInfoRenderer? = null,
                        @SerialName("itemSectionRenderer")
                        val itemSectionRenderer: ItemSectionRenderer? = null,
                    ) {
                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.ItemSectionRenderer")
                        data class ItemSectionRenderer(
                            @SerialName("contents")
                            val contents: List<Content?>? = null,
                        ) {
                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
                            data class Content(
                                @SerialName("continuationItemRenderer")
                                val continuationItemRenderer: ContinuationItemRenderer? = null,
                            ) {
                                @Serializable @SerialName("io.github.aedev.flow.innertube.models.ContinuationItemRenderer")
                                data class ContinuationItemRenderer(
                                    @SerialName("trigger")
                                    val trigger: String? = null,
                                    @SerialName("continuationEndpoint")
                                    val continuationEndpoint: ContinuationEndpoint? = null,
                                ) {
                                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.ContinuationEndpoint")
                                    data class ContinuationEndpoint(
                                        @SerialName("clickTrackingParams")
                                        val clickTrackingParams: String? = null,
                                        @SerialName("continuationCommand")
                                        val continuationCommand: ContinuationCommand? = null,
                                    ) {
                                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.ContinuationCommand")
                                        data class ContinuationCommand(
                                            @SerialName("token")
                                            val token: String? = null,
                                            @SerialName("request")
                                            val request: String? = null,
                                        )
                                    }
                                }
                            }
                        }

                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.VideoPrimaryInfoRenderer")
                        data class VideoPrimaryInfoRenderer(
                            @SerialName("title")
                            val title: Title? = null,
                            @SerialName("viewCount")
                            val viewCount: ViewCount? = null,
                            @SerialName("dateText")
                            val dateText: DateText? = null,
                        ) {
                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.Title")
                            data class Title(
                                @SerialName("runs")
                                val runs: List<Run>? = null,
                            ) {
                                @Serializable @SerialName("io.github.aedev.flow.innertube.models.Run")
                                data class Run(
                                    @SerialName("text")
                                    val text: String? = null,
                                )
                            }

                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.ViewCount")
                            data class ViewCount(
                                @SerialName("videoViewCountRenderer")
                                val videoViewCountRenderer: VideoViewCountRenderer? = null,
                            ) {
                                @Serializable @SerialName("io.github.aedev.flow.innertube.models.VideoViewCountRenderer")
                                data class VideoViewCountRenderer(
                                    @SerialName("viewCount")
                                    val viewCount: VideoViewCountRenderer.ViewCount? = null,
                                ) {
                                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.ViewCount")
                                    data class ViewCount(
                                        @SerialName("simpleText")
                                        val simpleText: String? = null,
                                    )
                                }
                            }

                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.DateText")
                            data class DateText(
                                @SerialName("simpleText")
                                val simpleText: String? = null,
                            )
                        }

                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.VideoSecondaryInfoRenderer")
                        data class VideoSecondaryInfoRenderer(
                            @SerialName("owner")
                            val owner: Owner? = null,
                            @SerialName("attributedDescription")
                            val attributedDescription: AttributedDescription? = null,
                        ) {
                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.AttributedDescription")
                            data class AttributedDescription(
                                @SerialName("content")
                                val content: String? = null,
                            )

                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.Owner")
                            data class Owner(
                                @SerialName("videoOwnerRenderer")
                                val videoOwnerRenderer: VideoOwnerRenderer? = null,
                            ) {
                                @Serializable @SerialName("io.github.aedev.flow.innertube.models.VideoOwnerRenderer")
                                data class VideoOwnerRenderer(
                                    @SerialName("thumbnail")
                                    val thumbnail: Thumbnail? = null,
                                    @SerialName("subscriberCountText")
                                    val subscriberCountText: SubscriberCountText? = null,
                                    @SerialName("title")
                                    val title: Title? = null,
                                    @SerialName("navigationEndpoint")
                                    val navigationEndpoint: NavigationEndpoint? = null,
                                ) {
                                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Thumbnail")
                                    data class Thumbnail(
                                        @SerialName("thumbnails")
                                        val thumbnails: List<com.viblyhz.innertube.models.Thumbnail>? = null,
                                    )

                                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.SubscriberCountText")
                                    data class SubscriberCountText(
                                        @SerialName("simpleText")
                                        val simpleText: String? = null,
                                    )

                                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Title")
                                    data class Title(
                                        @SerialName("runs")
                                        val runs: List<Run>? = null,
                                    ) {
                                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.Run")
                                        data class Run(
                                            @SerialName("text")
                                            val text: String? = null,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
