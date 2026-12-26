package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicQueueRenderer")
data class MusicQueueRenderer(
    val content: Content?,
    val header: Header?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
    data class Content(
        val playlistPanelRenderer: PlaylistPanelRenderer,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Header")
    data class Header(
        val musicQueueHeaderRenderer: MusicQueueHeaderRenderer?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicQueueHeaderRenderer")
        data class MusicQueueHeaderRenderer(
            val title: Runs?,
            val subtitle: Runs?,
        )
    }
}
