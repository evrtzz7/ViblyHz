package com.viblyhz.ui.screens.music

import android.net.Uri
import com.viblyhz.data.local.PlayerPreferences
import com.viblyhz.data.local.PrivacyGate
import com.viblyhz.data.local.ViewHistory
import com.viblyhz.data.localmedia.LocalMediaIds
import com.viblyhz.data.music.DownloadManager
import com.viblyhz.data.music.PlaylistRepository
import com.viblyhz.data.music.model.MusicTrack
import com.viblyhz.player.MusicResumePolicy
import com.viblyhz.player.MusicSkipPolicy
import com.viblyhz.utils.PerformanceDispatcher
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.io.File

/** What a tapped play reads from storage before it starts, and the history row it leaves behind. */
internal class MusicPlayStart(
    private val downloadManager: DownloadManager,
    private val viewHistory: ViewHistory,
    private val playerPreferences: PlayerPreferences,
    private val playlistRepository: PlaylistRepository,
    private val privacyGate: PrivacyGate,
) {
    /** Offline copies of [queue], so they play from the device instead of the network. */
    suspend fun downloadedUris(queue: List<MusicTrack>): Map<String, Uri> =
        withContext(PerformanceDispatcher.diskIO) {
            queue
                .mapNotNull { track ->
                    val path = downloadManager.getDownloadedTrackPath(track.videoId) ?: return@mapNotNull null
                    val uri = if (path.startsWith("content://")) Uri.parse(path) else Uri.fromFile(File(path))
                    track.videoId to uri
                }.toMap()
        }

    /** Where [track] should start: its saved place when it is long and resuming is on, else 0. */
    suspend fun resumePosition(track: MusicTrack): Long {
        if (!playerPreferences.musicResumeLongTracks.first()) return 0L
        return withContext(PerformanceDispatcher.diskIO) {
            val durationMs = track.duration * 1000L
            MusicResumePolicy.startPosition(
                savedPosition = viewHistory.getSavedPosition(track.videoId),
                durationMs = durationMs.takeIf { it > 0L } ?: viewHistory.getSavedDuration(track.videoId),
            )
        }
    }

    /** What a skip has to respect about the one song it goes to. */
    suspend fun skipStored(track: MusicTrack) =
        MusicSkipPolicy.Stored(
            downloadedFile = downloadedUris(listOf(track))[track.videoId],
            resumePositionMs = resumePosition(track),
        )

    /** The history a play of [track] leaves, tapped or reached by the player on its own. */
    suspend fun recordPlay(track: MusicTrack) {
        if (!LocalMediaIds.isLocal(track.videoId) && privacyGate.allowsListeningHistory()) playlistRepository.addToHistory(track)
        recordStart(track)
    }

    suspend fun recordStart(track: MusicTrack) =
        viewHistory.touchMusicEntry(
            videoId = track.videoId,
            duration = track.duration.toLong() * 1000,
            title = track.title,
            thumbnailUrl = track.thumbnailUrl,
            channelName = track.artist,
            channelId = track.channelId,
        )
}
