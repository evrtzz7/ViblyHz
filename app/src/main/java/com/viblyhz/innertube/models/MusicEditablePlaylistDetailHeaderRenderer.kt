package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.MusicEditablePlaylistDetailHeaderRenderer")
data class MusicEditablePlaylistDetailHeaderRenderer(
    val header: Header,
    val editHeader: EditHeader
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.Header")
    data class Header(
        val musicDetailHeaderRenderer: MusicDetailHeaderRenderer?,
        val musicResponsiveHeaderRenderer: MusicResponsiveHeaderRenderer?
    )

    @Serializable @SerialName("com.viblyhz.innertube.models.EditHeader")
    data class EditHeader(
        val musicPlaylistEditHeaderRenderer: MusicPlaylistEditHeaderRenderer?
    )
}

@Serializable @SerialName("com.viblyhz.innertube.models.MusicDetailHeaderRenderer")
data class MusicDetailHeaderRenderer(
    val title: Runs,
    val subtitle: Runs,
    val secondSubtitle: Runs,
    val description: Runs?,
    val thumbnail: ThumbnailRenderer,
    val menu: Menu,
)

@Serializable @SerialName("com.viblyhz.innertube.models.MusicPlaylistEditHeaderRenderer")
data class MusicPlaylistEditHeaderRenderer(
    val editTitle: Runs?
)
