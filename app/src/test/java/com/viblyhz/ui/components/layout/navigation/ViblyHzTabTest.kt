package com.viblyhz.ui.components.layout.navigation

import com.viblyhz.data.local.DEFAULT_NAV_TAB_ORDER
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ViblyHzTabTest {
    @Test
    fun hiddenHomeFallsBackToFirstVisibleDestination() {
        val visibility = NavigationVisibility(home = false, shorts = false, music = false)

        val resolved =
            resolveDefaultViblyHzTab(
                preferredId = ViblyHzTab.Home.id,
                order = listOf(0, 4, 3, 1, 2, 5, 6),
                visibility = visibility,
            )

        assertEquals(ViblyHzTab.Library, resolved)
        assertFalse(visibleViblyHzTabs(listOf(0, 4, 3), visibility).contains(ViblyHzTab.Home))
    }

    @Test
    fun reEnabledHomeRestoresAHomeDefault() {
        val resolved =
            resolveDefaultViblyHzTab(
                preferredId = ViblyHzTab.Home.id,
                order = listOf(3, 0, 4),
                visibility = NavigationVisibility(home = true),
            )

        assertEquals(ViblyHzTab.Home, resolved)
    }

    @Test
    fun tabsFollowTheSavedOrder() {
        val tabs =
            visibleViblyHzTabs(
                order = listOf(4, 3, 2, 1, 0),
                visibility = NavigationVisibility(),
            )

        assertEquals(
            listOf(ViblyHzTab.Library, ViblyHzTab.Subscriptions, ViblyHzTab.Music, ViblyHzTab.Shorts, ViblyHzTab.Home),
            tabs,
        )
    }

    @Test
    fun aSavedOrderMissingNewerTabsAppendsThemInDefaultOrder() {
        val tabs =
            visibleViblyHzTabs(
                order = listOf(3, 0),
                visibility = NavigationVisibility(search = true, categories = true),
            )

        assertEquals(
            listOf(
                ViblyHzTab.Subscriptions,
                ViblyHzTab.Home,
                ViblyHzTab.Shorts,
                ViblyHzTab.Music,
                ViblyHzTab.Library,
                ViblyHzTab.Search,
                ViblyHzTab.Explore,
            ),
            tabs,
        )
    }

    @Test
    fun unknownPersistedIdsAreIgnored() {
        val tabs = visibleViblyHzTabs(order = listOf(42, 4, -1, 3), visibility = NavigationVisibility())

        assertEquals(ViblyHzTab.Library, tabs.first())
        assertEquals(tabs.distinct(), tabs)
    }

    @Test
    fun persistedIdsNeverChange() {
        assertEquals(DEFAULT_NAV_TAB_ORDER, ViblyHzTab.entries.map(ViblyHzTab::id))
        ViblyHzTab.entries.forEach { tab -> assertEquals(tab, ViblyHzTab.fromId(tab.id)) }
    }

    /**
     * Settings and Notifications live in the top bar of every root destination, which only works if
     * a root destination always exists. Subscriptions and Library are unconditional in
     * [visibleViblyHzTabs]; this pins that down so hiding tabs can never orphan those screens.
     */
    @Test
    fun everyVisibilityCombinationKeepsAnUnhideableRootDestination() {
        val orders =
            listOf(
                DEFAULT_NAV_TAB_ORDER,
                listOf(6, 5, 4, 3, 2, 1, 0),
                listOf(4, 3),
                emptyList(),
            )

        for (bits in 0 until 32) {
            val visibility =
                NavigationVisibility(
                    home = bits and 1 != 0,
                    shorts = bits and 2 != 0,
                    music = bits and 4 != 0,
                    search = bits and 8 != 0,
                    categories = bits and 16 != 0,
                )

            for (order in orders) {
                val visible = visibleViblyHzTabs(order, visibility)
                assertTrue(
                    "no unhideable root destination for $visibility / $order",
                    visible.contains(ViblyHzTab.Subscriptions) || visible.contains(ViblyHzTab.Library),
                )

                val resolved = resolveDefaultViblyHzTab(ViblyHzTab.Home.id, order, visibility)
                assertTrue(
                    "resolved default $resolved is not visible for $visibility / $order",
                    visible.contains(resolved),
                )
            }
        }
    }

    @Test
    fun theDownloadsTabIsOffUntilTurnedOn() {
        assertFalse(ViblyHzTab.Downloads in visibleViblyHzTabs(DEFAULT_NAV_TAB_ORDER, NavigationVisibility()))
        assertEquals(
            ViblyHzTab.Downloads,
            visibleViblyHzTabs(listOf(3, 0), NavigationVisibility(downloads = true)).last(),
        )
    }

    @Test
    fun theLocalMediaTabJoinsAnOldSavedOrderAtTheEndOnlyWhenTurnedOn() {
        val savedBeforeTheTab = listOf(7, 6, 5, 4, 3, 2, 1, 0)

        assertFalse(ViblyHzTab.LocalMedia in visibleViblyHzTabs(savedBeforeTheTab, NavigationVisibility()))
        assertEquals(
            ViblyHzTab.LocalMedia,
            visibleViblyHzTabs(savedBeforeTheTab, NavigationVisibility(localMedia = true)).last(),
        )
    }

    @Test
    fun topBarSearchHidesOnlyWhenAskedAndSearchIsATab() {
        val withSearch = listOf(ViblyHzTab.Home, ViblyHzTab.Subscriptions, ViblyHzTab.Search)
        val withoutSearch = listOf(ViblyHzTab.Home, ViblyHzTab.Subscriptions)

        assertFalse(topBarSearchVisible(withSearch, hide = true))
        assertTrue(topBarSearchVisible(withSearch, hide = false))
        assertTrue(topBarSearchVisible(withoutSearch, hide = true))
        assertTrue(topBarSearchVisible(withoutSearch, hide = false))
    }

    @Test
    fun aSearchTabBehindMoreStillHidesTheTopBarSearch() {
        val tabs = ViblyHzTab.entries.toList()
        val (shown, overviblyhz) = splitTabsForOverviblyhz(tabs, capacity = 5)

        assertFalse(ViblyHzTab.Search in shown)
        assertTrue(ViblyHzTab.Search in overviblyhz)
        assertFalse(topBarSearchVisible(tabs, hide = true))
    }
}
