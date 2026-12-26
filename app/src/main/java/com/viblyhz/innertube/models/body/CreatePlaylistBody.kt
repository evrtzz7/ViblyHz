package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.body.CreatePlaylistBody")
data class CreatePlaylistBody(
    val context: Context,
    val title: String,
    val privacyStatus: String = PrivacyStatus.PRIVATE,
    val videoIds: List<String>? = null
) {
    object PrivacyStatus {
        const val PRIVATE = "PRIVATE"
        const val PUBLIC = "PUBLIC"
        const val UNLISTED = "UNLISTED"
    }
}
