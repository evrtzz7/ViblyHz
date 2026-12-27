package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.body.PlaylistDeleteBody")
data class PlaylistDeleteBody(
    val context: Context,
    val playlistId: String
)
