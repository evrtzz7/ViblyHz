package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.Thumbnails")
data class Thumbnails(
    val thumbnails: List<Thumbnail>,
)

@Serializable @SerialName("io.github.aedev.flow.innertube.models.Thumbnail")
data class Thumbnail(
    val url: String,
    val width: Int?,
    val height: Int?,
)
