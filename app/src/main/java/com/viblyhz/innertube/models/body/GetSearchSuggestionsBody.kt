package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("com.viblyhz.innertube.models.body.GetSearchSuggestionsBody")
data class GetSearchSuggestionsBody(
    val context: Context,
    val input: String,
)
