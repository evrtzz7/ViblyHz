package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Response for the InnerTube `live_chat/get_live_chat` endpoint. Models text, super-chat (paid)
 * and membership messages plus the next continuation token + server-recommended poll interval.
 * All fields default so partial/unknown payloads never throw
 */
@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.GetLiveChatResponse")
data class GetLiveChatResponse(
    val continuationContents: ContinuationContents? = null,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationContents")
    data class ContinuationContents(
        val liveChatContinuation: LiveChatContinuation? = null,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.LiveChatContinuation")
    data class LiveChatContinuation(
        val continuations: List<Continuation> = emptyList(),
        val actions: List<Action> = emptyList(),
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Continuation")
    data class Continuation(
        val timedContinuationData: ContinuationData? = null,
        val invalidationContinuationData: ContinuationData? = null,
        val reloadContinuationData: ContinuationData? = null,
        val liveChatReplayContinuationData: ContinuationData? = null,
        val playerSeekContinuationData: ContinuationData? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ContinuationData")
        data class ContinuationData(
            val continuation: String? = null,
            val timeoutMs: Long? = null,
        )

        fun token(): String? =
            timedContinuationData?.continuation
                ?: invalidationContinuationData?.continuation
                ?: reloadContinuationData?.continuation

        fun timeoutMs(): Long? = timedContinuationData?.timeoutMs ?: invalidationContinuationData?.timeoutMs
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Action")
    data class Action(
        val addChatItemAction: AddChatItemAction? = null,
        val replayChatItemAction: ReplayChatItemAction? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ReplayChatItemAction")
        data class ReplayChatItemAction(
            val actions: List<Action> = emptyList(),
            val videoOffsetTimeMsec: String? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AddChatItemAction")
        data class AddChatItemAction(
            val item: Item? = null,
        )

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Item")
        data class Item(
            val liveChatTextMessageRenderer: ChatMessageRenderer? = null,
            val liveChatPaidMessageRenderer: ChatMessageRenderer? = null,
            val liveChatMembershipItemRenderer: ChatMessageRenderer? = null,
        )
    }

    // One renderer shape covering text / paid / membership messages
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ChatMessageRenderer")
    data class ChatMessageRenderer(
        val id: String? = null,
        val message: Message? = null,
        val headerSubtext: Message? = null,
        val authorName: Text? = null,
        val authorPhoto: ChatImage? = null,
        val timestampText: Text? = null,
        val authorBadges: List<AuthorBadge> = emptyList(),
        // Super-chat only:
        val purchaseAmountText: Text? = null,
        val bodyBackgroundColor: Long? = null,
        val headerBackgroundColor: Long? = null,
    )

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Message")
    data class Message(
        val runs: List<Run> = emptyList(),
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Run")
        data class Run(
            val text: String? = null,
            val emoji: Emoji? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Emoji")
            data class Emoji(
                val emojiId: String? = null,
                val shortcuts: List<String> = emptyList(),
                val isCustomEmoji: Boolean? = null,
                val image: ChatImage? = null,
            )

            fun displayText(): String =
                when {
                    text != null -> {
                        text
                    }

                    emoji != null -> {
                        val unicode = emoji.emojiId?.takeIf { emoji.isCustomEmoji != true }
                        unicode ?: emoji.shortcuts.firstOrNull() ?: emoji.emojiId ?: ""
                    }

                    else -> {
                        ""
                    }
                }
        }

        fun plainText(): String = runs.joinToString("") { it.displayText() }
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Text")
    data class Text(
        val simpleText: String? = null,
        val runs: List<Message.Run> = emptyList(),
    ) {
        fun value(): String? = simpleText ?: runs.joinToString("") { it.displayText() }.takeIf { it.isNotEmpty() }
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ChatImage")
    data class ChatImage(
        val thumbnails: List<Thumb> = emptyList(),
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Thumb")
        data class Thumb(
            val url: String? = null,
            val width: Int? = null,
            val height: Int? = null,
        )

        fun bestUrl(): String? = thumbnails.maxByOrNull { it.height ?: 0 }?.url
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AuthorBadge")
    data class AuthorBadge(
        val liveChatAuthorBadgeRenderer: Renderer? = null,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Renderer")
        data class Renderer(
            val tooltip: String? = null,
            val icon: Icon? = null,
            val customThumbnail: ChatImage? = null,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Icon")
            data class Icon(
                val iconType: String? = null,
            )
        }
    }
}
