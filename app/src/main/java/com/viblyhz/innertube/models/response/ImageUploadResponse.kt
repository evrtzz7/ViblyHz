package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.response.ImageUploadResponse")
data class ImageUploadResponse(
    val encryptedBlobId: String
)
