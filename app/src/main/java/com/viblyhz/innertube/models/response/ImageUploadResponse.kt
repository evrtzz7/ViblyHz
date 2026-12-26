package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ImageUploadResponse")
data class ImageUploadResponse(
    val encryptedBlobId: String
)
