package com.viblyhz.ui.screens.music

import com.viblyhz.data.local.PrivacyGate
import com.viblyhz.data.local.ViewHistory
import com.viblyhz.data.localmedia.LocalMediaIds
import com.viblyhz.data.music.PlaylistRepository
import com.viblyhz.data.music.model.MusicTrack
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class MusicPlayStartTest {
    private val viewHistory: ViewHistory = mockk(relaxed = true)
    private val playlists: PlaylistRepository = mockk(relaxed = true)
    private val track = MusicTrack(videoId = "song", title = "Salt Line", artist = "Harbour Lights", thumbnailUrl = "", duration = 200)

    private fun playStart(
        deepViblyHz: Boolean = false,
        historyPaused: Boolean = false,
    ) = MusicPlayStart(
        downloadManager = mockk(relaxed = true),
        viewHistory = viewHistory,
        playerPreferences = mockk(relaxed = true),
        playlistRepository = playlists,
        privacyGate =
            PrivacyGate(
                deepViblyHzActive = { deepViblyHz },
                watchHistoryPaused = { historyPaused },
                scrobbleDuringDeepViblyHz = { false },
            ),
    )

    @Test
    fun `a play joins the recently played list and touches its history row`() =
        runTest {
            playStart().recordPlay(track)

            coVerify(exactly = 1) { playlists.addToHistory(track) }
            coVerify(exactly = 1) { viewHistory.touchMusicEntry("song", 200_000L, "Salt Line", "", "Harbour Lights", any(), any()) }
        }

    @Test
    fun `Deep Flow keeps the song out of the recently played list and leaves the history row to its own rule`() =
        runTest {
            playStart(deepViblyHz = true).recordPlay(track)

            coVerify(exactly = 0) { playlists.addToHistory(any()) }
            coVerify(exactly = 1) { viewHistory.touchMusicEntry("song", any(), any(), any(), any(), any(), any()) }
        }

    @Test
    fun `paused watch history keeps the song out of the recently played list`() =
        runTest {
            playStart(historyPaused = true).recordPlay(track)

            coVerify(exactly = 0) { playlists.addToHistory(any()) }
        }

    @Test
    fun `device files never join the recently played list`() =
        runTest {
            playStart().recordPlay(track.copy(videoId = LocalMediaIds.of(7)))

            coVerify(exactly = 0) { playlists.addToHistory(any()) }
        }
}
