package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

/** The first `updated_metadata` request names the video; every later one sends only the continuation. */
@Serializable @SerialName("com.viblyhz.innertube.models.body.UpdatedMetadataBody")
data class UpdatedMetadataBody(
    val context: Context,
    val videoId: String? = null,
    val continuation: String? = null,
)
