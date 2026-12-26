package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive

@Serializable @SerialName("io.github.aedev.flow.innertube.models.ResponseContext")
data class ResponseContext(
    val visitorData: String?,
    val serviceTrackingParams: List<ServiceTrackingParam>?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.ServiceTrackingParam")
    data class ServiceTrackingParam(
        val params: List<Param>,
        val service: String,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.Param")
        data class Param(
            val key: String,
            val value: String,
        )
    }
}

/** How long the server lets this response be reused, from `responseContext.maxAgeSeconds`; null when it allows none. */
fun JsonElement.responseMaxAgeSeconds(): Int? =
    ((this as? JsonObject)?.get("responseContext") as? JsonObject)
        ?.get("maxAgeSeconds")
        ?.let { runCatching { it.jsonPrimitive.intOrNull }.getOrNull() }
        ?.takeIf { it > 0 }
