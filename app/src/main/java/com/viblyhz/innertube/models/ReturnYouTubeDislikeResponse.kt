package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.ReturnYouTubeDislikeResponse")
data class ReturnYouTubeDislikeResponse(
    val id: String? = null,
    val dateCreated: String? = null,
    val likes: Int? = null,
    val dislikes: Int? = null,
    val rating: Double? = null,
    val viewCount: Int? = null,
    val deleted: Boolean? = null,
)
