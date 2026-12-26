package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicShelfRenderer")
data class MusicShelfRenderer(
    val title: Runs?,
    val contents: List<Content>?,
    val continuations: List<Continuation>?,
    val bottomEndpoint: NavigationEndpoint?,
    val moreContentButton: Button?,
    val subheaders: List<Subheader>? = null,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
    data class Content(
        val musicResponsiveListItemRenderer: MusicResponsiveListItemRenderer?,
        val continuationItemRenderer: ContinuationItemRenderer?,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Subheader")
    data class Subheader(
        val musicSideAlignedItemRenderer: MusicSideAlignedItemRenderer?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicSideAlignedItemRenderer")
        data class MusicSideAlignedItemRenderer(
            val startItems: List<StartItem>?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.StartItem")
        data class StartItem(
            val musicSortFilterButtonRenderer: MusicSortFilterButtonRenderer?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicSortFilterButtonRenderer")
        data class MusicSortFilterButtonRenderer(
            val menu: SortFilterMenu?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.SortFilterMenu")
        data class SortFilterMenu(
            val musicMultiSelectMenuRenderer: MusicMultiSelectMenuRenderer?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicMultiSelectMenuRenderer")
        data class MusicMultiSelectMenuRenderer(
            val options: List<Option>?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.Option")
        data class Option(
            val musicMultiSelectMenuItemRenderer: MusicMultiSelectMenuItemRenderer?,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicMultiSelectMenuItemRenderer")
        data class MusicMultiSelectMenuItemRenderer(
            val formItemEntityKey: String?,
        )
    }
}

fun List<MusicShelfRenderer.Content>.getItems(): List<MusicResponsiveListItemRenderer> = mapNotNull { it.musicResponsiveListItemRenderer }

fun List<MusicShelfRenderer.Content>.getContinuation(): String? =
    firstOrNull { it.continuationItemRenderer != null }
        ?.continuationItemRenderer
        ?.continuationEndpoint
        ?.continuationCommand
        ?.token
