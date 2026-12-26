package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.MusicNavigationButtonRenderer")
data class MusicNavigationButtonRenderer(
    val buttonText: Runs,
    val solid: Solid?,
    val iconStyle: IconStyle?,
    val clickCommand: NavigationEndpoint,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.Solid")
    data class Solid(
        val leftStripeColor: Long,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.IconStyle")
    data class IconStyle(
        val icon: Icon,
    )
}
