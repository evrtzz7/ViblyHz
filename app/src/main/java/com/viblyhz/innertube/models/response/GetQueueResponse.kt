package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.PlaylistPanelRenderer
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.GetQueueResponse")
data class GetQueueResponse(
    val queueDatas: List<QueueData>,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.QueueData")
    data class QueueData(
        val content: PlaylistPanelRenderer.Content,
    )
}
