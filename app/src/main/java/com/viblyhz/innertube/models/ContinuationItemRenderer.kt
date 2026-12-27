package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.ContinuationItemRenderer")
data class ContinuationItemRenderer(
    val continuationEndpoint: ContinuationEndpoint?,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.ContinuationEndpoint")
    data class ContinuationEndpoint(
        val continuationCommand: ContinuationCommand?,
    ) {
        @Serializable @SerialName("com.viblyhz.innertube.models.ContinuationCommand")
        data class ContinuationCommand(
            val token: String?,
        )
    }
}
