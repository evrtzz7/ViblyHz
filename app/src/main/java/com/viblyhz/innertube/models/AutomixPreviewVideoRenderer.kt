package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.AutomixPreviewVideoRenderer")
data class AutomixPreviewVideoRenderer(
    val content: Content,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.Content")
    data class Content(
        val automixPlaylistVideoRenderer: AutomixPlaylistVideoRenderer,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.AutomixPlaylistVideoRenderer")
        data class AutomixPlaylistVideoRenderer(
            val navigationEndpoint: NavigationEndpoint,
        )
    }
}
