package com.viblyhz.ui.tv.navigation

import com.google.common.truth.Truth.assertThat
import com.viblyhz.ui.components.layout.navigation.ViblyHzTab
import com.viblyhz.ui.components.layout.navigation.NavigationVisibility
import org.junit.Test

class TvTabsTest {
    private val allOn = NavigationVisibility(home = true, shorts = true, music = true, search = true, categories = true)

    @Test
    fun `follows the user's order and leaves Shorts and Explore off`() {
        val order = listOf(ViblyHzTab.Library, ViblyHzTab.Shorts, ViblyHzTab.Music, ViblyHzTab.Explore, ViblyHzTab.Home).map(ViblyHzTab::id)

        val tabs = tvNavigation(order, defaultTabId = ViblyHzTab.Home.id, visibility = allOn).tabs

        assertThat(tabs.take(3)).containsExactly(ViblyHzTab.Library, ViblyHzTab.Music, ViblyHzTab.Home).inOrder()
        assertThat(tabs).containsNoneOf(ViblyHzTab.Shorts, ViblyHzTab.Explore)
    }

    @Test
    fun `always shows Search, which TV has nowhere else to put`() {
        val tabs = tvNavigation(emptyList(), ViblyHzTab.Home.id, NavigationVisibility(search = false)).tabs

        assertThat(tabs).contains(ViblyHzTab.Search)
    }

    @Test
    fun `hides the tabs the user hid`() {
        val tabs = tvNavigation(emptyList(), ViblyHzTab.Home.id, NavigationVisibility(home = false, music = false)).tabs

        assertThat(tabs).containsNoneOf(ViblyHzTab.Home, ViblyHzTab.Music)
    }

    @Test
    fun `opens on the user's default tab, or the first tab when TV leaves it off`() {
        assertThat(tvNavigation(emptyList(), ViblyHzTab.Library.id, allOn).startTab).isEqualTo(ViblyHzTab.Library)

        val fromShorts = tvNavigation(emptyList(), ViblyHzTab.Shorts.id, allOn)
        assertThat(fromShorts.startTab).isEqualTo(fromShorts.tabs.first())
    }

    @Test
    fun `roots are the tabs plus Settings`() {
        val navigation = tvNavigation(emptyList(), ViblyHzTab.Home.id, allOn)

        assertThat(navigation.rootRoutes).containsExactlyElementsIn(navigation.tabs.map(ViblyHzTab::route) + TV_SETTINGS_ROUTE)
    }

    private val navigation = TvNavigation(listOf(ViblyHzTab.Home, ViblyHzTab.Music, ViblyHzTab.Library), startTab = ViblyHzTab.Home)

    @Test
    fun `a root brought back with a page on top still owns the rail`() {
        val channel = "channel/{channelId}"

        assertThat(navigation.ownerRoot(listOf(null, ViblyHzTab.Home.route, ViblyHzTab.Music.route, channel))).isEqualTo(ViblyHzTab.Music.route)
        assertThat(navigation.ownerRoot(listOf(null, ViblyHzTab.Home.route, channel))).isEqualTo(ViblyHzTab.Home.route)
        assertThat(navigation.ownerRoot(listOf(ViblyHzTab.Home.route, TV_SETTINGS_ROUTE, "settings/page"))).isEqualTo(TV_SETTINGS_ROUTE)
    }

    @Test
    fun `a stack with no root belongs to the start tab`() {
        assertThat(navigation.ownerRoot(listOf(null, "channel/{channelId}"))).isEqualTo(ViblyHzTab.Home.route)
    }
}
