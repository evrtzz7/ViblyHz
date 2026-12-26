package com.viblyhz.innertube.models

import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.Icon")
data class Icon(
    val iconType: String,
)
