package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.body.GetLiveChatBody")
data class GetLiveChatBody(
    val context: Context,
    val continuation: String,
    val currentPlayerState: CurrentPlayerState? = null,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.body.CurrentPlayerState")
    data class CurrentPlayerState(
        val playerOffsetMs: String,
    )
}
