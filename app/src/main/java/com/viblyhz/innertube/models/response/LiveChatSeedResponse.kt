package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.LiveChatSeedResponse")
data class LiveChatSeedResponse(
    val contents: Contents? = null,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Contents")
    data class Contents(
        val twoColumnWatchNextResults: TwoColumnWatchNextResults? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TwoColumnWatchNextResults")
        data class TwoColumnWatchNextResults(
            val conversationBar: ConversationBar? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ConversationBar")
            data class ConversationBar(
                val liveChatRenderer: LiveChatRenderer? = null,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.LiveChatRenderer")
                data class LiveChatRenderer(
                    val continuations: List<Continuation> = emptyList(),
                    val isReplay: Boolean? = null,
                ) {
                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Continuation")
                    data class Continuation(
                        val reloadContinuationData: ReloadContinuationData? = null,
                    ) {
                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ReloadContinuationData")
                        data class ReloadContinuationData(
                            val continuation: String? = null,
                        )
                    }
                }
            }
        }
    }

    // The seed continuation token
    fun seedContinuation(): String? =
        contents
            ?.twoColumnWatchNextResults
            ?.conversationBar
            ?.liveChatRenderer
            ?.continuations
            ?.firstOrNull()
            ?.reloadContinuationData
            ?.continuation

    /** The seed of a finished stream's chat; null for a live one, or when replay is off. */
    fun replayContinuation(): String? =
        seedContinuation()?.takeIf {
            contents
                ?.twoColumnWatchNextResults
                ?.conversationBar
                ?.liveChatRenderer
                ?.isReplay == true
        }
}
