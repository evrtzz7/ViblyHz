package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.body.SearchBody")
data class SearchBody(
    val context: Context,
    val query: String?,
    val params: String?,
    val continuation: String? = null,
)
