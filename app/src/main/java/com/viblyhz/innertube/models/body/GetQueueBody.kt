package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.body.GetQueueBody")
data class GetQueueBody(
    val context: Context,
    val videoIds: List<String>?,
    val playlistId: String?,
)
