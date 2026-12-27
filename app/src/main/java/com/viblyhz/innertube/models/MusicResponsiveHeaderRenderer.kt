package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.MusicResponsiveHeaderRenderer")
data class MusicResponsiveHeaderRenderer(
    val thumbnail: ThumbnailRenderer?,
    val buttons: List<Button>,
    val title: Runs,
    val subtitle: Runs,
    val secondSubtitle: Runs?,
    val straplineTextOne: Runs?,
    val subtitleBadge: List<Badges>? = null,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.Button")
    data class Button(
        val musicPlayButtonRenderer: MusicPlayButtonRenderer?,
        val menuRenderer: Menu.MenuRenderer?,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.MusicPlayButtonRenderer")
        data class MusicPlayButtonRenderer(
            val playNavigationEndpoint: NavigationEndpoint?,
        )
    }
}
