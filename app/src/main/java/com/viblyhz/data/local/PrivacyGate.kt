package com.viblyhz.data.local

import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * What Deep ViblyHz and paused watch history allow to be recorded. Writers ask here instead of reading
 * the preferences themselves, so every one of them follows the same rules.
 */
@Singleton
class PrivacyGate internal constructor(
    private val deepViblyHzActive: suspend () -> Boolean,
    private val watchHistoryPaused: suspend () -> Boolean,
    private val scrobbleDuringDeepViblyHz: suspend () -> Boolean,
) {
    @Inject
    constructor(preferences: PlayerPreferences) : this(
        deepViblyHzActive = preferences::isDeepViblyHzCurrentlyActive,
        watchHistoryPaused = { preferences.watchHistoryPaused.first() },
        scrobbleDuringDeepViblyHz = { preferences.deepViblyHzScrobble.first() },
    )

    /** Deep ViblyHz is on and its timer has not run out. */
    suspend fun isDeepViblyHzActive(): Boolean = deepViblyHzActive()

    suspend fun isWatchHistoryPaused(): Boolean = watchHistoryPaused()

    /** Listens go to scrobbling services unless Deep ViblyHz is on and the user kept them private. */
    suspend fun allowsScrobbling(): Boolean = !deepViblyHzActive() || scrobbleDuringDeepViblyHz()

    /**
     * Songs go into the recently played list that music recommendations read only while Deep ViblyHz is
     * off and watch history runs. "Save to watch history" in Deep ViblyHz keeps history without teaching
     * recommendations, so it does not open this list.
     */
    suspend fun allowsListeningHistory(): Boolean = !deepViblyHzActive() && !watchHistoryPaused()

    /** Searches stay out of history during Deep ViblyHz, whatever the watch history switch says. */
    suspend fun allowsSearchHistory(): Boolean = !deepViblyHzActive()
}
