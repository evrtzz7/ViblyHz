package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.BrowseEndpoint.BrowseEndpointContextSupportedConfigs.BrowseEndpointContextMusicConfig.Companion.MUSIC_PAGE_TYPE_ALBUM
import com.viblyhz.innertube.models.BrowseEndpoint.BrowseEndpointContextSupportedConfigs.BrowseEndpointContextMusicConfig.Companion.MUSIC_PAGE_TYPE_ARTIST
import com.viblyhz.innertube.models.BrowseEndpoint.BrowseEndpointContextSupportedConfigs.BrowseEndpointContextMusicConfig.Companion.MUSIC_PAGE_TYPE_AUDIOBOOK
import com.viblyhz.innertube.models.BrowseEndpoint.BrowseEndpointContextSupportedConfigs.BrowseEndpointContextMusicConfig.Companion.MUSIC_PAGE_TYPE_PLAYLIST
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.Endpoint")
sealed class Endpoint

@Serializable @SerialName("io.github.aedev.flow.innertube.models.WatchEndpoint")
data class WatchEndpoint(
    val videoId: String? = null,
    val playlistId: String? = null,
    val playlistSetVideoId: String? = null,
    val params: String? = null,
    val index: Int? = null,
    val watchEndpointMusicSupportedConfigs: WatchEndpointMusicSupportedConfigs? = null,
) : Endpoint() {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.WatchEndpointMusicSupportedConfigs")
    data class WatchEndpointMusicSupportedConfigs(
        val watchEndpointMusicConfig: WatchEndpointMusicConfig,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.WatchEndpointMusicConfig")
        data class WatchEndpointMusicConfig(
            val musicVideoType: String,
        ) {
            companion object {
                const val MUSIC_VIDEO_TYPE_OMV = "MUSIC_VIDEO_TYPE_OMV"
                const val MUSIC_VIDEO_TYPE_UGC = "MUSIC_VIDEO_TYPE_UGC"
                const val MUSIC_VIDEO_TYPE_ATV = "MUSIC_VIDEO_TYPE_ATV"
            }
        }
    }
}

@Serializable @SerialName("io.github.aedev.flow.innertube.models.BrowseEndpoint")
data class BrowseEndpoint(
    val browseId: String,
    val params: String? = null,
    val browseEndpointContextSupportedConfigs: BrowseEndpointContextSupportedConfigs? = null,
) : Endpoint() {
    val isArtistEndpoint: Boolean
        get() = browseEndpointContextSupportedConfigs?.browseEndpointContextMusicConfig?.pageType == MUSIC_PAGE_TYPE_ARTIST
    val isAlbumEndpoint: Boolean
        get() =
            browseEndpointContextSupportedConfigs?.browseEndpointContextMusicConfig?.pageType == MUSIC_PAGE_TYPE_ALBUM ||
                browseEndpointContextSupportedConfigs?.browseEndpointContextMusicConfig?.pageType == MUSIC_PAGE_TYPE_AUDIOBOOK
    val isPlaylistEndpoint: Boolean
        get() = browseEndpointContextSupportedConfigs?.browseEndpointContextMusicConfig?.pageType == MUSIC_PAGE_TYPE_PLAYLIST

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.BrowseEndpointContextSupportedConfigs")
    data class BrowseEndpointContextSupportedConfigs(
        val browseEndpointContextMusicConfig: BrowseEndpointContextMusicConfig,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.BrowseEndpointContextMusicConfig")
        data class BrowseEndpointContextMusicConfig(
            val pageType: String,
        ) {
            companion object {
                const val MUSIC_PAGE_TYPE_ALBUM = "MUSIC_PAGE_TYPE_ALBUM"
                const val MUSIC_PAGE_TYPE_AUDIOBOOK = "MUSIC_PAGE_TYPE_AUDIOBOOK"
                const val MUSIC_PAGE_TYPE_PLAYLIST = "MUSIC_PAGE_TYPE_PLAYLIST"
                const val MUSIC_PAGE_TYPE_ARTIST = "MUSIC_PAGE_TYPE_ARTIST"
                const val MUSIC_PAGE_TYPE_LIBRARY_ARTIST = "MUSIC_PAGE_TYPE_LIBRARY_ARTIST"
                const val MUSIC_PAGE_TYPE_USER_CHANNEL = "MUSIC_PAGE_TYPE_USER_CHANNEL"
                const val MUSIC_PAGE_TYPE_UNKNOWN = "MUSIC_PAGE_TYPE_UNKNOWN"
                const val MUSIC_PAGE_TYPE_PODCAST_SHOW_DETAIL_PAGE = "MUSIC_PAGE_TYPE_PODCAST_SHOW_DETAIL_PAGE"
                const val MUSIC_PAGE_TYPE_TRACK_LYRICS = "MUSIC_PAGE_TYPE_TRACK_LYRICS"
                const val MUSIC_PAGE_TYPE_TRACK_RELATED = "MUSIC_PAGE_TYPE_TRACK_RELATED"
            }
        }
    }
}

@Serializable @SerialName("io.github.aedev.flow.innertube.models.SearchEndpoint")
data class SearchEndpoint(
    val params: String?,
    val query: String,
) : Endpoint()

@Serializable @SerialName("io.github.aedev.flow.innertube.models.FeedbackEndpoint")
data class FeedbackEndpoint(
    val feedbackToken: String,
) : Endpoint()

@Serializable @SerialName("io.github.aedev.flow.innertube.models.QueueAddEndpoint")
data class QueueAddEndpoint(
    val queueInsertPosition: String,
    val queueTarget: QueueTarget,
) : Endpoint() {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.QueueTarget")
    data class QueueTarget(
        val videoId: String? = null,
        val playlistId: String? = null,
    )
}

@Serializable @SerialName("io.github.aedev.flow.innertube.models.ShareEntityEndpoint")
data class ShareEntityEndpoint(
    val serializedShareEntity: String,
) : Endpoint()

@Serializable @SerialName("io.github.aedev.flow.innertube.models.DefaultServiceEndpoint")
data class DefaultServiceEndpoint(
    var subscribeEndpoint: SubscribeEndpoint?,
    var feedbackEndpoint: FeedbackEndpoint?,
) : Endpoint() {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.SubscribeEndpoint")
    data class SubscribeEndpoint(
        val channelIds: List<String>,
        val params: String? = null,
    ) : Endpoint()
}

@Serializable @SerialName("io.github.aedev.flow.innertube.models.ToggledServiceEndpoint")
data class ToggledServiceEndpoint(
    var feedbackEndpoint: FeedbackEndpoint?,
) : Endpoint()
