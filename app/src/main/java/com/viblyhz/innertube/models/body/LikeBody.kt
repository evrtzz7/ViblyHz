package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.body.LikeBody")
data class LikeBody(
    val context: Context,
    val target: Target,
) {
    @Serializable @SerialName("com.viblyhz.innertube.models.body.Target")
    sealed class Target {
        @Serializable @SerialName("com.viblyhz.innertube.models.body.Target.VideoTarget")
        data class VideoTarget(val videoId: String) : Target()
        @Serializable @SerialName("com.viblyhz.innertube.models.body.Target.PlaylistTarget")
        data class PlaylistTarget(val playlistId: String) : Target()
    }
}
