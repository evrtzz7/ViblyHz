/*
 * Copyright (C) 2025-2026 Flow | A-EDev
 * Modified for ViblyHz by evrtzz7 (https://github.com/evrtzz7/ViblyHz).
 *
 * This file is part of Flow (https://github.com/Flow-Tube/Flow).
 */

package com.viblyhz.ui.screens.home

import com.google.common.truth.Truth.assertThat
import com.viblyhz.data.local.LikedVideosRepository
import com.viblyhz.data.local.VideoHistoryEntry
import com.viblyhz.data.local.ViewHistory
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class HomeFeedSourcesSeedTest {
    private fun entry(id: String) =
        VideoHistoryEntry(videoId = id, position = 590, duration = 600, timestamp = 1_000L, title = "Video $id", thumbnailUrl = "")

    @Test
    fun `a disliked video is never a related seed however much of it was watched`() =
        runTest {
            val viewHistory: ViewHistory =
                mockk {
                    coEvery { getRecentVideoHistory(any(), any()) } returns
                        listOf(entry("kept"), entry("disliked"))
                }
            val liked: LikedVideosRepository = mockk { coEvery { dislikedVideoIds() } returns setOf("disliked") }
            val sources = HomeFeedSources(mockk(), mockk(), viewHistory, liked, mockk(), mockk(relaxed = true))

            assertThat(sources.historySeedInputs().map { it.id }).containsExactly("kept")
        }
}
