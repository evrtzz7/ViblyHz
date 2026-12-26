package com.viblyhz.data.recognition.shazam

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.ShazamRequestJson")
data class ShazamRequestJson(
    @SerialName("geolocation") val geolocation: Geolocation,
    @SerialName("signature") val signature: Signature,
    @SerialName("timestamp") val timestamp: Long,
    @SerialName("timezone") val timezone: String
) {
    @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Geolocation")
    data class Geolocation(
        @SerialName("altitude") val altitude: Double,
        @SerialName("latitude") val latitude: Double,
        @SerialName("longitude") val longitude: Double
    )

    @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Signature")
    data class Signature(
        @SerialName("samplems") val samplems: Long,
        @SerialName("timestamp") val timestamp: Long,
        @SerialName("uri") val uri: String
    )
}

@Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.ShazamResponseJson")
data class ShazamResponseJson(
    @SerialName("track") val track: Track? = null,
    @SerialName("tagid") val tagid: String? = null
) {
    @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Track")
    data class Track(
        @SerialName("key") val key: String? = null,
        @SerialName("title") val title: String? = null,
        @SerialName("subtitle") val subtitle: String? = null,
        @SerialName("images") val images: Images? = null,
        @SerialName("hub") val hub: Hub? = null,
        @SerialName("sections") val sections: List<Section?>? = null,
        @SerialName("url") val url: String? = null,
        @SerialName("isrc") val isrc: String? = null,
        @SerialName("genres") val genres: Genres? = null
    ) {
        @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Images")
        data class Images(
            @SerialName("coverart") val coverart: String? = null,
            @SerialName("coverarthq") val coverarthq: String? = null
        )

        @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Hub")
        data class Hub(
            @SerialName("options") val options: List<Option?>? = null,
            @SerialName("providers") val providers: List<Provider?>? = null
        ) {
            @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Option")
            data class Option(
                @SerialName("actions") val actions: List<OptionAction?>? = null,
                @SerialName("type") val type: String? = null,
                @SerialName("providername") val providername: String? = null
            ) {
                @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.OptionAction")
                data class OptionAction(
                    @SerialName("type") val type: String? = null,
                    @SerialName("uri") val uri: String? = null
                )
            }

            @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Provider")
            data class Provider(
                @SerialName("caption") val caption: String? = null,
                @SerialName("actions") val actions: List<ProviderAction?>? = null
            ) {
                @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.ProviderAction")
                data class ProviderAction(
                    @SerialName("type") val type: String? = null,
                    @SerialName("uri") val uri: String? = null
                )
            }
        }

        @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Section")
        data class Section(
            @SerialName("type") val type: String? = null,
            @SerialName("metadata") val metadata: List<Metadata?>? = null,
            @SerialName("text") val text: List<String>? = null
        ) {
            @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Metadata")
            data class Metadata(
                @SerialName("title") val title: String? = null,
                @SerialName("text") val text: String? = null
            )
        }

        @Serializable @SerialName("io.github.aedev.flow.data.recognition.shazam.Genres")
        data class Genres(
            @SerialName("primary") val primary: String? = null
        )
    }
}
