package com.viblyhz.ui.screens.settings.home

import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.stringResource
import com.viblyhz.BuildConfig
import com.viblyhz.R
import com.viblyhz.data.recommendation.ViblyHzPersona
import com.viblyhz.ui.components.settings.SettingsDestination
import com.viblyhz.ui.components.settings.SettingsGroupScope
import com.viblyhz.ui.components.settings.SettingsListScope
import com.viblyhz.ui.components.settings.SettingsTarget
import com.viblyhz.ui.components.settings.nav
import com.viblyhz.ui.components.settings.switch
import com.viblyhz.ui.components.shared.DeepViblyHzState
import com.viblyhz.ui.components.shared.ViblyHzNavRow
import com.viblyhz.ui.components.shared.ViblyHzSwitchRow
import com.viblyhz.ui.components.shared.deepViblyHzStatus
import com.viblyhz.ui.screens.settings.index.DestinationIndex
import com.viblyhz.ui.screens.settings.index.HomeIndex

@Immutable
internal data class SettingsHomeState(
    val selected: SettingsDestination?,
    val persona: ViblyHzPersona?,
    val deepViblyHz: DeepViblyHzState,
    /** Shown on the update row while a check the user started is running; null when idle. */
    val updateCheckingLabel: String?,
    /** Attached to the [selected] page's row, so a host can return focus to it. */
    val selectedRowFocus: FocusRequester? = null,
)

internal class SettingsHomeActions(
    val onOpen: (SettingsTarget) -> Unit,
    val onOpenDonations: () -> Unit,
    val onDeepViblyHzChange: (Boolean) -> Unit,
    val onDurationClick: () -> Unit,
    val onSaveHistoryChange: (Boolean) -> Unit,
    val onScrobbleChange: (Boolean) -> Unit,
    val onShowOnSearchChange: (Boolean) -> Unit,
    val onCheckForUpdates: () -> Unit,
)

/** The settings list when no search is running. */
internal fun SettingsListScope.homeContent(
    state: SettingsHomeState,
    actions: SettingsHomeActions,
) {
    item(HomeIndex.persona.key) {
        PersonaEntryCard(
            persona = state.persona,
            selected = state.selected == SettingsDestination.TASTE,
            onOpen = { actions.onOpen(SettingsTarget(SettingsDestination.TASTE)) },
            modifier = state.selectedFocusModifier(SettingsDestination.TASTE),
        )
    }

    fun SettingsGroupScope.page(destination: SettingsDestination) =
        nav(
            entry = DestinationIndex.entry(destination),
            onClick = { actions.onOpen(SettingsTarget(destination)) },
            icon = destinationIcon(destination),
            selected = state.selected == destination,
            showChevron = state.selected == null,
            modifier = state.selectedFocusModifier(destination),
        )

    // TV Home has no logo to long-press.
    val deepViblyHzHint = R.string.deep_viblyhz_long_press_hint.takeUnless { onTv }
    group(key = "home.engine", header = R.string.settings_viblyhz_engine_header, footer = deepViblyHzHint) {
        row(HomeIndex.deepViblyHz.key) { shape ->
            ViblyHzSwitchRow(
                title = stringResource(HomeIndex.deepViblyHz.title),
                supportingText = deepViblyHzStatus(state.deepViblyHz) ?: stringResource(R.string.deep_viblyhz_mode_subtitle),
                checked = state.deepViblyHz.active,
                onCheckedChange = actions.onDeepViblyHzChange,
                leadingIcon = HomeRowIcons.DeepViblyHz,
                shape = shape,
            )
        }
        row(HomeIndex.deepViblyHzDuration.key) { shape ->
            ViblyHzNavRow(
                title = stringResource(HomeIndex.deepViblyHzDuration.title),
                supportingText = deepViblyHzDurationLabel(state.deepViblyHz.expireHours),
                onClick = actions.onDurationClick,
                leadingIcon = HomeRowIcons.DeepViblyHzDuration,
                shape = shape,
            )
        }
        switch(
            HomeIndex.deepViblyHzHistory,
            checked = state.deepViblyHz.saveToHistory,
            onCheckedChange = actions.onSaveHistoryChange,
            icon = HomeRowIcons.DeepViblyHzHistory,
        )
        switch(
            HomeIndex.deepViblyHzScrobble,
            checked = state.deepViblyHz.scrobble,
            onCheckedChange = actions.onScrobbleChange,
            icon = HomeRowIcons.DeepViblyHzScrobble,
        )
        switch(
            HomeIndex.deepViblyHzOnSearch,
            checked = state.deepViblyHz.showOnSearch,
            onCheckedChange = actions.onShowOnSearchChange,
            icon = HomeRowIcons.DeepViblyHzOnSearch,
        )
        page(SettingsDestination.TOPICS)
    }
    group(key = "home.look", header = R.string.settings_group_look) {
        page(SettingsDestination.APPEARANCE)
        page(SettingsDestination.LANGUAGE_REGION)
        page(SettingsDestination.WIDGETS)
    }
    group(key = "home.watching", header = R.string.settings_group_watching) {
        page(SettingsDestination.PLAYBACK)
        page(SettingsDestination.QUALITY)
        page(SettingsDestination.CONTENT)
        page(SettingsDestination.INTEGRATIONS)
    }
    group(key = "home.data", header = R.string.settings_group_data) {
        page(SettingsDestination.PROFILES)
        page(SettingsDestination.BACKUP)
        page(SettingsDestination.SYNC)
        page(SettingsDestination.HISTORY)
        page(SettingsDestination.DOWNLOADS)
    }
    group(key = "home.system", header = R.string.settings_group_system) {
        page(SettingsDestination.NOTIFICATIONS)
        page(SettingsDestination.NETWORK)
    }
    group(key = "home.about", header = R.string.settings_header_about) {
        if (BuildConfig.UPDATER_ENABLED) {
            nav(
                HomeIndex.checkForUpdates,
                onClick = actions.onCheckForUpdates,
                value = state.updateCheckingLabel,
                enabled = state.updateCheckingLabel == null,
                showChevron = false,
                icon = HomeRowIcons.Updates,
            )
        }
    }
}

private fun SettingsHomeState.selectedFocusModifier(destination: SettingsDestination): Modifier =
    selectedRowFocus?.takeIf { selected == destination }?.let { Modifier.focusRequester(it) } ?: Modifier
