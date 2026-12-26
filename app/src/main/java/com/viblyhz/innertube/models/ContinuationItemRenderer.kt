package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.ContinuationItemRenderer")
data class ContinuationItemRenderer(
    val continuationEndpoint: ContinuationEndpoint?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.ContinuationEndpoint")
    data class ContinuationEndpoint(
        val continuationCommand: ContinuationCommand?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.ContinuationCommand")
        data class ContinuationCommand(
            val token: String?,
        )
    }
}
