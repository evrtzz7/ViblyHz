package com.viblyhz.discord

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DiscordFossIsolationTest {
    @Test
    fun `foss classpath excludes functional Discord implementation`() {
        val forbiddenClasses = listOf(
            "com.viblyhz.discord.DiscordTokenStore",
            "com.viblyhz.discord.DiscordAuthTokens",
            "com.viblyhz.discord.DiscordPlaybackSource",
            "com.viblyhz.discord.DiscordPresenceCoordinator",
            "com.viblyhz.discord.KizzyDiscordPresenceTransport",
            "com.viblyhz.discord.KizzyGatewayProtocol",
        )

        forbiddenClasses.forEach { className ->
            assertThat(runCatching { Class.forName(className) }.isFailure).isTrue()
        }
    }

    @Test
    fun `foss runtime reports Discord unavailable`() {
        assertThat(DiscordPresenceRuntime.settingsState.value.isAvailable).isFalse()
        assertThat(DiscordPresenceRuntime.settingsState.value.isEnabled).isFalse()
        assertThat(DiscordPresenceRuntime.settingsState.value.summary)
            .isEqualTo(DiscordSettingsSummary.UNAVAILABLE)
    }
}
