package com.viblyhz.ui.tv.navigation

import androidx.compose.runtime.Immutable
import com.viblyhz.ui.components.layout.navigation.ViblyHzTab
import com.viblyhz.ui.components.layout.navigation.NavigationVisibility
import com.viblyhz.ui.components.layout.navigation.resolveDefaultViblyHzTab
import com.viblyhz.ui.components.layout.navigation.visibleViblyHzTabs

/** The rail's foot: Settings is a TV root destination, not a tab the user orders. */
const val TV_SETTINGS_ROUTE = "settings"

/** The rail's tabs in the user's order, and the tab the app opens on. */
@Immutable
data class TvNavigation(
    val tabs: List<ViblyHzTab>,
    val startTab: ViblyHzTab,
) {
    val rootRoutes: Set<String> get() = tabs.mapTo(mutableSetOf(), ViblyHzTab::route) + TV_SETTINGS_ROUTE

    /**
     * The root whose pages are showing: the nearest root from the top of [stackRoutes]. A root brought back
     * keeps the pages opened over it, so the route on top is not enough.
     */
    fun ownerRoot(stackRoutes: List<String?>): String {
        val roots = rootRoutes
        return stackRoutes.asReversed().firstOrNull { it in roots } ?: startTab.route
    }
}

/**
 * The user's tabs as TV shows them. Shorts and Explore stay off TV, and Search is always on: a phone
 * keeps it in the top bar, which TV does not have.
 */
fun tvNavigation(
    order: List<Int>,
    defaultTabId: Int,
    visibility: NavigationVisibility,
): TvNavigation {
    val tvVisibility = visibility.copy(shorts = false, search = true, categories = false)
    return TvNavigation(
        tabs = visibleViblyHzTabs(order, tvVisibility),
        startTab = resolveDefaultViblyHzTab(defaultTabId, order, tvVisibility),
    )
}
