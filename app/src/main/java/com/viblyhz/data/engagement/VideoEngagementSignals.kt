package com.viblyhz.data.engagement

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import com.viblyhz.data.model.Video
import com.viblyhz.data.recommendation.ViblyHzNeuroEngine
import com.viblyhz.data.recommendation.InteractionType
import com.viblyhz.data.repository.YouTubeRepository
import javax.inject.Inject

/**
 * The learning signals an engagement action feeds the recommendation engine.
 *
 * [ViblyHzNeuroEngine] is still reached through a context-keyed global, so this is the one place that
 * touches it: every engagement caller injects this instead, which keeps the global access isolated
 * behind a dependency a test can replace.
 */
class VideoEngagementSignals
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
        private val repository: YouTubeRepository,
    ) {
        suspend fun channelSubscriptionChanged(
            channelId: String,
            channelName: String,
            subscribed: Boolean,
        ) = ViblyHzNeuroEngine.onChannelSubscriptionChanged(context, channelId, channelName, subscribed)

        suspend fun videoInteraction(
            video: Video,
            interactionType: InteractionType,
        ) {
            ViblyHzNeuroEngine.onVideoInteraction(context, video, interactionType)
        }

        /** Learns a newly subscribed channel's declared keyword tags. */
        suspend fun channelTagsLearned(channelId: String) = repository.learnChannelTags(context, channelId)
    }
