package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.MusicShelfRenderer")
data class MusicShelfRenderer(
    val title: Runs?,
    val contents: List<Content>?,
    val continuations: List<Continuation>?,
    val bottomEndpoint: NavigationEndpoint?,
    val moreContentButton: Button?,
    val subheaders: List<Subheader>? = null,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.Content")
    data class Content(
        val musicResponsiveListItemRenderer: MusicResponsiveListItemRenderer?,
        val continuationItemRenderer: ContinuationItemRenderer?,
    )

    @Serializable @SerialName("com.viblyhz.innertube.models.Subheader")
    data class Subheader(
        val musicSideAlignedItemRenderer: MusicSideAlignedItemRenderer?,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.MusicSideAlignedItemRenderer")
        data class MusicSideAlignedItemRenderer(
            val startItems: List<StartItem>?,
        )

        @Serializable @SerialName("com.viblyhz.innertube.models.StartItem")
        data class StartItem(
            val musicSortFilterButtonRenderer: MusicSortFilterButtonRenderer?,
        )

        @Serializable @SerialName("com.viblyhz.innertube.models.MusicSortFilterButtonRenderer")
        data class MusicSortFilterButtonRenderer(
            val menu: SortFilterMenu?,
        )

        @Serializable @SerialName("com.viblyhz.innertube.models.SortFilterMenu")
        data class SortFilterMenu(
            val musicMultiSelectMenuRenderer: MusicMultiSelectMenuRenderer?,
        )

        @Serializable @SerialName("com.viblyhz.innertube.models.MusicMultiSelectMenuRenderer")
        data class MusicMultiSelectMenuRenderer(
            val options: List<Option>?,
        )

        @Serializable @SerialName("com.viblyhz.innertube.models.Option")
        data class Option(
            val musicMultiSelectMenuItemRenderer: MusicMultiSelectMenuItemRenderer?,
        )

        @Serializable @SerialName("com.viblyhz.innertube.models.MusicMultiSelectMenuItemRenderer")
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
