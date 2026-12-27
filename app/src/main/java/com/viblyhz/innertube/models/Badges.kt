package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.Badges")
data class Badges(
    val musicInlineBadgeRenderer: MusicInlineBadgeRenderer?,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.MusicInlineBadgeRenderer")
    data class MusicInlineBadgeRenderer(
        val icon: Icon,
    )
}
