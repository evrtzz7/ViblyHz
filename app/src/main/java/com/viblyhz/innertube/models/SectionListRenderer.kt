package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonNames

@Serializable @SerialName("io.github.aedev.flow.innertube.models.SectionListRenderer")
data class SectionListRenderer(
    val header: Header?,
    val contents: List<Content>?,
    val continuations: List<Continuation>?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Header")
    data class Header(
        val chipCloudRenderer: ChipCloudRenderer?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.ChipCloudRenderer")
        data class ChipCloudRenderer(
            val chips: List<Chip>,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.Chip")
            data class Chip(
                val chipCloudChipRenderer: ChipCloudChipRenderer,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.ChipCloudChipRenderer")
                data class ChipCloudChipRenderer(
                    val isSelected: Boolean = false,
                    val navigationEndpoint: NavigationEndpoint,
                    val onDeselectedCommand: NavigationEndpoint? = null,
                    // The close button doesn't have the following two fields
                    val text: Runs?,
                    val uniqueId: String?,
                )
            }
        }
    }

    @OptIn(ExperimentalSerializationApi::class)
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
    data class Content(
        @JsonNames("musicImmersiveCarouselShelfRenderer")
        val musicCarouselShelfRenderer: MusicCarouselShelfRenderer?,
        val musicShelfRenderer: MusicShelfRenderer?,
        val musicCardShelfRenderer: MusicCardShelfRenderer?,
        val musicPlaylistShelfRenderer: MusicPlaylistShelfRenderer?,
        val musicDescriptionShelfRenderer: MusicDescriptionShelfRenderer?,
        val musicResponsiveHeaderRenderer: MusicResponsiveHeaderRenderer?,
        val musicEditablePlaylistDetailHeaderRenderer: MusicEditablePlaylistDetailHeaderRenderer?,
        val gridRenderer: GridRenderer?,
        val itemSectionRenderer: ItemSectionRenderer? = null,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.ItemSectionRenderer")
    data class ItemSectionRenderer(
        val contents: List<MusicShelfRenderer.Content>?,
    )
}
