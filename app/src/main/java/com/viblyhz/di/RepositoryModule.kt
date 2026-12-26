package com.viblyhz.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import com.viblyhz.data.local.PlayerPreferences
import com.viblyhz.data.repository.YouTubeRepository
import com.viblyhz.platform.memory.DeviceTier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideYouTubeRepository(
        playerPreferences: PlayerPreferences,
        deviceTier: DeviceTier,
    ): YouTubeRepository = YouTubeRepository.getInstance(playerPreferences).also { it.limitWatchCache(deviceTier.watchCacheEntries) }

    @Provides
    @Singleton
    fun provideSubscriptionRepository(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.local.SubscriptionRepository =
        com.viblyhz.data.local.SubscriptionRepository
            .getInstance(context)

    @Provides
    @Singleton
    fun provideLikedVideosRepository(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.local.LikedVideosRepository =
        com.viblyhz.data.local.LikedVideosRepository
            .getInstance(context)

    @Provides
    @Singleton
    fun provideViewHistory(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.local.ViewHistory =
        com.viblyhz.data.local.ViewHistory
            .getInstance(context)

    @Provides
    @Singleton
    fun provideHomeFeedCacheRepository(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.local.HomeFeedCacheRepository =
        com.viblyhz.data.local
            .HomeFeedCacheRepository(context)

    @Provides
    @Singleton
    fun provideMusicPlaylistRepository(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.music.PlaylistRepository =
        com.viblyhz.data.music
            .PlaylistRepository(context)

    // VideoDownloadManager is now @Singleton @Inject — Hilt provides it automatically
    @Provides
    @Singleton
    fun providePlayerPreferences(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.local.PlayerPreferences =
        com.viblyhz.data.local
            .PlayerPreferences(context)

    /** Transitional: the music player manager still reaches the queue store through getInstance, so this hands injected consumers the same instance. */
    @Provides
    @Singleton
    fun provideQueuePersistence(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.local.QueuePersistence =
        com.viblyhz.data.local.QueuePersistence
            .getInstance(context)

    /**
     * Transitional: [com.viblyhz.data.local.BackupRepository] still builds its own
     * collaborators, so it is provided here rather than injected through its constructor. One
     * instance serves the whole app.
     */
    @Provides
    @Singleton
    fun provideBackupRepository(
        @ApplicationContext context: Context,
    ): com.viblyhz.data.local.BackupRepository =
        com.viblyhz.data.local
            .BackupRepository(context)
}
