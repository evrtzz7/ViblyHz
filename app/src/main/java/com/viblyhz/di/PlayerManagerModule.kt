package com.viblyhz.di

import dagger.Lazy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.viblyhz.data.local.ViewHistory
import com.viblyhz.data.localmedia.LocalMediaIds
import com.viblyhz.data.localmedia.LocalSubtitles
import com.viblyhz.data.recommendation.ViblyHzNeuroEngine
import com.viblyhz.data.video.OfflineSubtitleStore
import com.viblyhz.data.video.VideoDownloadManager
import com.viblyhz.player.EnhancedPlayerManager
import com.viblyhz.player.FeedExclusionsSource
import com.viblyhz.player.LocalCaptionSource
import com.viblyhz.player.LocalCaptions
import com.viblyhz.player.LocalCopySource
import com.viblyhz.player.PlaybackResumePolicy
import com.viblyhz.player.ResumePositionSource
import com.viblyhz.player.WatchedSuggestions
import com.viblyhz.player.WatchedSuggestionsSource
import com.viblyhz.player.dlna.StreamProxyServer
import com.viblyhz.player.shorts.ShortsPlayerPool
import com.viblyhz.utils.PerformanceDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class NetworkIoDispatcher

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class IoDispatcher

/**
 * Transitional providers around the player-path singletons so consumers can inject them instead of
 * reaching for the static accessors. Every provider delegates to the existing singleton, so object
 * identity and first-creation timing are unchanged (see CLAUDE.md, DI rule 10).
 */
@Module
@InstallIn(SingletonComponent::class)
object PlayerManagerModule {
    @Provides
    fun provideEnhancedPlayerManager(
        videoDownloadManager: VideoDownloadManager,
        neuroEngine: Lazy<ViblyHzNeuroEngine>,
        localSubtitles: Lazy<LocalSubtitles>,
        offlineSubtitleStore: Lazy<OfflineSubtitleStore>,
        watchedSuggestions: Lazy<WatchedSuggestions>,
        viewHistory: Lazy<ViewHistory>,
    ): EnhancedPlayerManager =
        EnhancedPlayerManager.getInstance().also {
            it.localCopySource =
                LocalCopySource { videoId ->
                    LocalMediaIds.videoUri(videoId)?.toString() ?: videoDownloadManager.localCopyPath(videoId)
                }
            it.localCaptionSource =
                LocalCaptionSource { videoId, path ->
                    val subtitles = localSubtitles.get()
                    val own =
                        if (LocalMediaIds.isLocal(videoId)) subtitles.beside(path) else offlineSubtitleStore.get().load(videoId)
                    LocalCaptions(own + subtitles.picked(videoId), subtitles.offsetMs(videoId))
                }
            it.feedExclusionsSource = FeedExclusionsSource { neuroEngine.get().feedExclusions() }
            it.watchedSuggestionsSource = WatchedSuggestionsSource { videos -> watchedSuggestions.get().watchedAmong(videos) }
            it.resumePositionSource =
                ResumePositionSource { videoId ->
                    val history = viewHistory.get()
                    PlaybackResumePolicy.resolveStartPosition(
                        savedPosition = history.getSavedPosition(videoId),
                        durationMs = history.getSavedDuration(videoId),
                        resumeAllowed = true,
                    )
                }
        }

    @Provides
    fun provideShortsPlayerPool(): ShortsPlayerPool = ShortsPlayerPool.getInstance()

    /** Transitional: the cast proxy is still a legacy singleton, shared with DLNA casting. */
    @Provides
    fun provideStreamProxyServer(): StreamProxyServer = StreamProxyServer.getInstance()

    @Provides
    @NetworkIoDispatcher
    fun provideNetworkIoDispatcher(): CoroutineDispatcher = PerformanceDispatcher.networkIO

    @Provides
    @IoDispatcher
    fun provideIoDispatcher(): CoroutineDispatcher = PerformanceDispatcher.diskIO
}
