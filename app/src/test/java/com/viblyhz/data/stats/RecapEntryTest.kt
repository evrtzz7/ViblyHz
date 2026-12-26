package com.viblyhz.data.stats

import com.google.common.truth.Truth.assertThat
import com.viblyhz.data.local.PrivacyGate
import kotlinx.coroutines.test.runTest
import org.junit.Test

class RecapEntryTest {
    private fun gate(
        deepViblyHz: Boolean,
        historyPaused: Boolean,
    ) = PrivacyGate(
        deepViblyHzActive = { deepViblyHz },
        watchHistoryPaused = { historyPaused },
        scrobbleDuringDeepViblyHz = { false },
    )

    @Test
    fun `everything is recorded when nothing is paused`() =
        runTest {
            RecapEntry.entries.forEach { assertThat(it.allowed(gate(deepViblyHz = false, historyPaused = false))).isTrue() }
        }

    @Test
    fun `Deep Flow keeps searches, actions and views out`() =
        runTest {
            val gate = gate(deepViblyHz = true, historyPaused = false)

            assertThat(RecapEntry.ACTIVITY.allowed(gate)).isFalse()
            assertThat(RecapEntry.VIEW.allowed(gate)).isFalse()
        }

    @Test
    fun `paused watch history keeps views out but still counts searches`() =
        runTest {
            val gate = gate(deepViblyHz = false, historyPaused = true)

            assertThat(RecapEntry.VIEW.allowed(gate)).isFalse()
            assertThat(RecapEntry.ACTIVITY.allowed(gate)).isTrue()
        }

    @Test
    fun `forgetting stored data always goes through`() =
        runTest {
            assertThat(RecapEntry.FORGET.allowed(gate(deepViblyHz = true, historyPaused = true))).isTrue()
        }
}
