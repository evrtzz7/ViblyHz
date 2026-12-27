package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.body.SubscribeBody")
data class SubscribeBody(
    val channelIds: List<String>,
    val context: Context,
)
