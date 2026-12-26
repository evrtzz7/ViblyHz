package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.AutomixPreviewVideoRenderer")
data class AutomixPreviewVideoRenderer(
    val content: Content,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Content")
    data class Content(
        val automixPlaylistVideoRenderer: AutomixPlaylistVideoRenderer,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.AutomixPlaylistVideoRenderer")
        data class AutomixPlaylistVideoRenderer(
            val navigationEndpoint: NavigationEndpoint,
        )
    }
}
