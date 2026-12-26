package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.CreatePlaylistResponse")
data class CreatePlaylistResponse(
    val playlistId: String
)
