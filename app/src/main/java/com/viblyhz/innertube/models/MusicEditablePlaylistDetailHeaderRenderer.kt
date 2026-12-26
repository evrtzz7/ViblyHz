package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicEditablePlaylistDetailHeaderRenderer")
data class MusicEditablePlaylistDetailHeaderRenderer(
    val header: Header,
    val editHeader: EditHeader
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Header")
    data class Header(
        val musicDetailHeaderRenderer: MusicDetailHeaderRenderer?,
        val musicResponsiveHeaderRenderer: MusicResponsiveHeaderRenderer?
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.EditHeader")
    data class EditHeader(
        val musicPlaylistEditHeaderRenderer: MusicPlaylistEditHeaderRenderer?
    )
}

@Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicDetailHeaderRenderer")
data class MusicDetailHeaderRenderer(
    val title: Runs,
    val subtitle: Runs,
    val secondSubtitle: Runs,
    val description: Runs?,
    val thumbnail: ThumbnailRenderer,
    val menu: Menu,
)

@Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicPlaylistEditHeaderRenderer")
data class MusicPlaylistEditHeaderRenderer(
    val editTitle: Runs?
)
