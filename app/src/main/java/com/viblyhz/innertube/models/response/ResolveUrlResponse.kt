package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.NavigationEndpoint
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.response.ResolveUrlResponse")
data class ResolveUrlResponse(
    val endpoint: NavigationEndpoint? = null,
)
