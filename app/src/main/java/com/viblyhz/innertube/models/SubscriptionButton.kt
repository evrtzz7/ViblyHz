package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.SubscriptionButton")
data class SubscriptionButton(
    val subscribeButtonRenderer: SubscribeButtonRenderer,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.SubscribeButtonRenderer")
    data class SubscribeButtonRenderer(
        val subscribed: Boolean,
        val channelId: String,
        val subscriberCountText: Runs? = null,
    )
}
