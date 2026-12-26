package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.Button")
data class Button(
    val buttonRenderer: ButtonRenderer,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.ButtonRenderer")
    data class ButtonRenderer(
        val text: Runs,
        val navigationEndpoint: NavigationEndpoint?,
        val command: NavigationEndpoint?,
        val icon: Icon?,
    )
}
