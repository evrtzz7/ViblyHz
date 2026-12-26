package com.viblyhz.ui

import com.viblyhz.ui.components.layout.navigation.ViblyHzTab
import com.viblyhz.ui.components.layout.navigation.NavigationVisibility
import com.viblyhz.ui.components.layout.navigation.visibleViblyHzTabs
import com.viblyhz.ui.screens.update.UPDATE_ROUTE
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NavigationDestinationsTest {
    @Test
    fun tabRootsMapToTheirTab() {
        ViblyHzTab.entries.filter { it != ViblyHzTab.Shorts }.forEach { tab ->
            assertEquals(tab, viblyhzTabForDestination(tab.route, shortsSourceArg = null))
        }
    }

    @Test
    fun onlyTheShortsFeedIsTheShortsTab() {
        assertEquals(ViblyHzTab.Shorts, viblyhzTabForDestination(SHORTS_ROUTE_PATTERN, shortsSourceArg = null))
        assertEquals(ViblyHzTab.Shorts, viblyhzTabForDestination(SHORTS_ROUTE_PATTERN, shortsSourceArg = "feed"))
        assertNull(viblyhzTabForDestination(SHORTS_ROUTE_PATTERN, shortsSourceArg = "feed:dQw4w9WgXcQ"))
        assertNull(viblyhzTabForDestination(SHORTS_ROUTE_PATTERN, shortsSourceArg = "saved:"))
    }

    @Test
    fun aVideoOpenedFromShortsPlaysOverTheFirstOtherTab() {
        assertEquals(ViblyHzTab.Music, exitTab(listOf(ViblyHzTab.Shorts, ViblyHzTab.Music, ViblyHzTab.Library), ViblyHzTab.Shorts))
        assertEquals(ViblyHzTab.Home, exitTab(listOf(ViblyHzTab.Home, ViblyHzTab.Shorts), ViblyHzTab.Shorts))
        assertEquals(ViblyHzTab.Home, exitTab(listOf(ViblyHzTab.Shorts), ViblyHzTab.Shorts))
        assertEquals(ViblyHzTab.Home, exitTab(emptyList(), ViblyHzTab.Shorts))
    }

    @Test
    fun backFromSearchAsTheOpeningTabLandsOnAVisibleTab() {
        val homeHidden =
            visibleViblyHzTabs(listOf(5, 0, 3, 4), NavigationVisibility(home = false, shorts = false, music = false, search = true))
        assertEquals(ViblyHzTab.Search, homeHidden.first())
        assertEquals(ViblyHzTab.Subscriptions, exitTab(homeHidden, ViblyHzTab.Search))
    }

    @Test
    fun detailScreensAreNotTabRoots() {
        listOf("settings", "settings/content", "playlists", "playlist/{playlistId}", "onboarding", null).forEach { route ->
            assertNull(viblyhzTabForDestination(route, shortsSourceArg = null))
        }
    }

    @Test
    fun routesFromOutsideTheGraphResolveToTheirTab() {
        assertEquals(ViblyHzTab.Search, viblyhzTabForRoute("search", downloadsTab = false))
        assertEquals(ViblyHzTab.Music, viblyhzTabForRoute("music", downloadsTab = false))
        listOf("downloads", "history", "musicRecognize", "musicPlayer/abc", "settings").forEach { route ->
            assertNull(viblyhzTabForRoute(route, downloadsTab = false))
        }
    }

    @Test
    fun theDownloadsPageOpensAsTheTabOnlyWhenTheBarHasIt() {
        assertEquals(ViblyHzTab.Downloads, viblyhzTabForRoute("downloads", downloadsTab = true))
        assertNull(viblyhzTabForRoute("downloads", downloadsTab = false))
        assertNull(viblyhzTabForDestination("downloads", shortsSourceArg = null))
    }

    @Test
    fun theLocalMediaPageOpensAsTheTabOnlyWhenTheBarHasIt() {
        assertEquals(ViblyHzTab.LocalMedia, viblyhzTabForRoute("localMedia", downloadsTab = false, localMediaTab = true))
        assertNull(viblyhzTabForRoute("localMedia", downloadsTab = true, localMediaTab = false))
        assertEquals(ViblyHzTab.LocalMedia, viblyhzTabForDestination("localMediaTab", shortsSourceArg = null))
        assertNull(viblyhzTabForDestination("localMedia", shortsSourceArg = null))
    }

    @Test
    fun searchIsTheOnlyTabWithoutTheBar() {
        ViblyHzTab.entries.forEach { tab -> assertEquals(tab != ViblyHzTab.Search, tab.showsNavigationBar()) }
        assertFalse((null as ViblyHzTab?).showsNavigationBar())
        assertTrue(ViblyHzTab.Home.showsNavigationBar())
    }

    @Test
    fun theSwitchPutsTheBarOnSearchOnly() {
        ViblyHzTab.entries.forEach { tab -> assertTrue(tab.showsNavigationBar(onSearch = true)) }
        assertFalse((null as ViblyHzTab?).showsNavigationBar(onSearch = true))
    }

    @Test
    fun onlyChannelIdsAreBrowsedDirectly() {
        assertEquals("UCXuqSBlHAE6Xw-yeJA0Tunw", youtubeChannelBrowseId("UCXuqSBlHAE6Xw-yeJA0Tunw"))
        assertEquals("UCXuqSBlHAE6Xw-yeJA0Tunw", youtubeChannelBrowseId("https://m.youtube.com/channel/UCXuqSBlHAE6Xw-yeJA0Tunw?si=abc"))
        assertNull(youtubeChannelBrowseId("@LinusTechTips"))
        assertNull(youtubeChannelBrowseId("https://www.youtube.com/@LinusTechTips"))
        assertNull(youtubeChannelBrowseId("https://www.youtube.com/c/LinusTechTips"))
        assertNull(youtubeChannelBrowseId(" "))
    }

    @Test
    fun channelHandlesUseHandleUrls() {
        assertEquals("https://www.youtube.com/@flow", youtubeChannelUrl("@flow"))
        assertEquals("https://www.youtube.com/@flow", youtubeChannelUrl("flow"))
        assertEquals(
            "https://www.youtube.com/channel/UC123",
            youtubeChannelUrl("UC123"),
        )
    }

    @Test
    fun malformedHandleChannelUrlsAreRepaired() {
        assertEquals(
            "https://www.youtube.com/@flow",
            youtubeChannelUrl("https://youtube.com/channel/@flow"),
        )
        assertEquals(
            "https://www.youtube.com/@flow",
            youtubeChannelUrl("https://m.youtube.com/@flow/videos"),
        )
    }

    @Test
    fun channelRoutesEncodeCanonicalUrls() {
        assertEquals(
            "channel?url=https%3A%2F%2Fwww.youtube.com%2F%40flow",
            youtubeChannelRoute("@flow"),
        )
    }

    @Test
    fun aTabTappedOnSearchOpenedAsAPageLeavesSearchFirst() {
        ViblyHzTab.entries.filter { it != ViblyHzTab.Search }.forEach { tapped ->
            assertEquals(
                TabTap.LEAVE_SEARCH,
                tabTapAction(tapped, ViblyHzTab.Search, ownerTab = ViblyHzTab.Home, searchIsTab = false, startTab = ViblyHzTab.Home),
            )
        }
    }

    @Test
    fun withASearchTabInTheBarOtherTabsSwitchAndKeepItsResults() {
        assertEquals(
            TabTap.SWITCH,
            tabTapAction(ViblyHzTab.Music, ViblyHzTab.Search, ownerTab = ViblyHzTab.Search, searchIsTab = true, startTab = ViblyHzTab.Home),
        )
        assertEquals(
            TabTap.SCROLL_TO_TOP,
            tabTapAction(ViblyHzTab.Search, ViblyHzTab.Search, ownerTab = ViblyHzTab.Search, searchIsTab = true, startTab = ViblyHzTab.Home),
        )
    }

    @Test
    fun theStartTabLeavesTheSearchTabLikeBack() {
        assertEquals(
            TabTap.LEAVE_SEARCH,
            tabTapAction(ViblyHzTab.Home, ViblyHzTab.Search, ownerTab = ViblyHzTab.Search, searchIsTab = true, startTab = ViblyHzTab.Home),
        )
        assertEquals(
            TabTap.LEAVE_SEARCH,
            tabTapAction(ViblyHzTab.Music, ViblyHzTab.Search, ownerTab = ViblyHzTab.Search, searchIsTab = true, startTab = ViblyHzTab.Music),
        )
        assertEquals(
            TabTap.SCROLL_TO_TOP,
            tabTapAction(ViblyHzTab.Search, ViblyHzTab.Search, ownerTab = ViblyHzTab.Search, searchIsTab = true, startTab = ViblyHzTab.Search),
        )
    }

    @Test
    fun theTabAlreadyOnItsFirstScreenScrollsToTheTop() {
        assertEquals(
            TabTap.SCROLL_TO_TOP,
            tabTapAction(ViblyHzTab.Home, ViblyHzTab.Home, ownerTab = ViblyHzTab.Home, searchIsTab = false, startTab = ViblyHzTab.Home),
        )
        assertEquals(
            TabTap.SCROLL_TO_TOP,
            tabTapAction(ViblyHzTab.Music, ViblyHzTab.Music, ownerTab = ViblyHzTab.Music, searchIsTab = true, startTab = ViblyHzTab.Home),
        )
    }

    @Test
    fun theOwningTabOnAPageInsideItGoesBackToItsFirstScreen() {
        assertEquals(
            TabTap.POP_TO_ROOT,
            tabTapAction(ViblyHzTab.Home, currentTab = null, ownerTab = ViblyHzTab.Home, searchIsTab = false, startTab = ViblyHzTab.Home),
        )
        assertEquals(
            TabTap.SWITCH,
            tabTapAction(ViblyHzTab.Music, currentTab = null, ownerTab = ViblyHzTab.Home, searchIsTab = false, startTab = ViblyHzTab.Home),
        )
    }

    @Test
    fun anotherTabSwitches() {
        assertEquals(
            TabTap.SWITCH,
            tabTapAction(ViblyHzTab.Music, ViblyHzTab.Home, ownerTab = ViblyHzTab.Home, searchIsTab = false, startTab = ViblyHzTab.Home),
        )
    }

    @Test
    fun innerPagesKeepTheBarOnlyWhenAskedFor() {
        assertTrue(navigationBarShown(null, "channel?url={channelUrl}", onSearch = false, onInnerPages = true))
        assertTrue(navigationBarShown(null, MUSIC_ARTIST_ROUTE_PATTERN, onSearch = false, onInnerPages = true))
        assertFalse(navigationBarShown(null, "channel?url={channelUrl}", onSearch = false, onInnerPages = false))
    }

    @Test
    fun settingsPlayersAndFullScreenFlowsNeverGetTheBar() {
        listOf("settings?target={target}", EQUALIZER_ROUTE, UPDATE_ROUTE, MUSIC_PLAYER_ROUTE_PATTERN, "player/{videoId}", "onboarding")
            .forEach { route -> assertFalse(route, navigationBarShown(null, route, onSearch = true, onInnerPages = true)) }
    }

    @Test
    fun tabRootsAndSearchKeepTheirOwnRules() {
        assertTrue(navigationBarShown(ViblyHzTab.Home, "home", onSearch = false, onInnerPages = false))
        assertFalse(navigationBarShown(ViblyHzTab.Search, "search", onSearch = false, onInnerPages = true))
        assertTrue(navigationBarShown(ViblyHzTab.Search, "search", onSearch = true, onInnerPages = false))
    }

    @Test
    fun everySearchPageIsTheSearchTab() {
        assertEquals(
            ViblyHzTab.Search,
            viblyhzTabForDestination(com.viblyhz.ui.screens.search.SEARCH_ROUTE_PATTERN, shortsSourceArg = null),
        )
    }

    @Test
    fun aTabBroughtBackWithAPageOnTopStillOwnsIt() {
        val tabs = listOf(ViblyHzTab.Home, ViblyHzTab.Explore, ViblyHzTab.Music)
        val homeRoute = viblyhzTabForDestination(ViblyHzTab.Home.route, null)
        val exploreRoute = viblyhzTabForDestination(ViblyHzTab.Explore.route, null)
        val channel = viblyhzTabForDestination("channel?url={channelUrl}", null)

        assertEquals(ViblyHzTab.Home, ownerTab(listOf(homeRoute, channel), tabs))
        assertEquals(ViblyHzTab.Explore, ownerTab(listOf(homeRoute, exploreRoute, channel), tabs))
        assertEquals(ViblyHzTab.Explore, ownerTab(listOf(homeRoute, exploreRoute, channel, channel), tabs))
    }

    @Test
    fun aSearchPageBelongsToTheTabUnderItUnlessSearchIsATab() {
        val stack = listOf(ViblyHzTab.Home, ViblyHzTab.Explore, ViblyHzTab.Search)

        assertEquals(ViblyHzTab.Explore, ownerTab(stack, listOf(ViblyHzTab.Home, ViblyHzTab.Explore)))
        assertEquals(ViblyHzTab.Search, ownerTab(stack, listOf(ViblyHzTab.Home, ViblyHzTab.Explore, ViblyHzTab.Search)))
    }

    @Test
    fun aStackWithNoVisibleTabHasNoOwner() {
        assertNull(ownerTab(listOf(null, ViblyHzTab.Home), listOf(ViblyHzTab.Music)))
    }

    @Test
    fun onlyATabsOwnFirstScreenIsLit() {
        val tabs = listOf(ViblyHzTab.Home, ViblyHzTab.Explore)

        assertEquals(ViblyHzTab.Home, highlightedTab(ViblyHzTab.Home, tabs))
        assertNull(highlightedTab(currentTab = null, tabs))
        assertNull(highlightedTab(ViblyHzTab.Search, tabs))
    }

    @Test
    fun tappingTheOwnerOnARestoredPageGoesToItsFirstScreen() {
        val owner = ownerTab(listOf(ViblyHzTab.Home, null), listOf(ViblyHzTab.Home, ViblyHzTab.Explore)) ?: ViblyHzTab.Home

        assertEquals(
            TabTap.POP_TO_ROOT,
            tabTapAction(ViblyHzTab.Home, currentTab = null, ownerTab = owner, searchIsTab = false, startTab = ViblyHzTab.Home),
        )
    }
}
