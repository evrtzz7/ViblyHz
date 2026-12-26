package com.viblyhz.data.local

import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Test

class PrivacyGateTest {
    private fun gate(
        deepViblyHz: Boolean,
        historyPaused: Boolean = false,
        scrobbleDuringDeepViblyHz: Boolean = false,
    ) = PrivacyGate(
        deepViblyHzActive = { deepViblyHz },
        watchHistoryPaused = { historyPaused },
        scrobbleDuringDeepViblyHz = { scrobbleDuringDeepViblyHz },
    )

    @Test
    fun `scrobbling runs while Deep Flow is off`() =
        runTest {
            assertThat(gate(deepViblyHz = false).allowsScrobbling()).isTrue()
        }

    @Test
    fun `Deep Flow stops scrobbling by default`() =
        runTest {
            assertThat(gate(deepViblyHz = true).allowsScrobbling()).isFalse()
        }

    @Test
    fun `Deep Flow scrobbles when the user chose to`() =
        runTest {
            assertThat(gate(deepViblyHz = true, scrobbleDuringDeepViblyHz = true).allowsScrobbling()).isTrue()
        }

    @Test
    fun `searches are saved while Deep Flow is off`() =
        runTest {
            assertThat(gate(deepViblyHz = false).allowsSearchHistory()).isTrue()
        }

    @Test
    fun `Deep Flow keeps searches out of history`() =
        runTest {
            assertThat(gate(deepViblyHz = true).allowsSearchHistory()).isFalse()
        }

    @Test
    fun `paused watch history does not change what Deep Flow does to searches`() =
        runTest {
            assertThat(gate(deepViblyHz = false, historyPaused = true).allowsSearchHistory()).isTrue()
            assertThat(gate(deepViblyHz = true, historyPaused = true).allowsSearchHistory()).isFalse()
        }

    @Test
    fun `the gate reports both settings as they are`() =
        runTest {
            val gate = gate(deepViblyHz = true, historyPaused = true)

            assertThat(gate.isDeepViblyHzActive()).isTrue()
            assertThat(gate.isWatchHistoryPaused()).isTrue()
        }

    @Test
    fun `songs join the listening history only with Deep Flow off and history running`() =
        runTest {
            assertThat(gate(deepViblyHz = false).allowsListeningHistory()).isTrue()
            assertThat(gate(deepViblyHz = true).allowsListeningHistory()).isFalse()
            assertThat(gate(deepViblyHz = false, historyPaused = true).allowsListeningHistory()).isFalse()
            assertThat(gate(deepViblyHz = true, historyPaused = true).allowsListeningHistory()).isFalse()
        }
}
