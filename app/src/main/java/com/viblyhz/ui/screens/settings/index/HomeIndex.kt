package com.viblyhz.ui.screens.settings.index

import com.viblyhz.R
import com.viblyhz.ui.components.settings.SettingAvailability
import com.viblyhz.ui.components.settings.SettingEntry
import com.viblyhz.ui.components.settings.SettingsDestination

/** Options that live directly on the settings list rather than on a page of their own. */
internal object HomeIndex {
    private val home = SettingsDestination.HOME

    val persona =
        SettingEntry(
            key = "home.persona",
            title = R.string.taste_title,
            summary = R.string.taste_summary,
            section = R.string.settings_viblyhz_engine_header,
            destination = home,
        )
    val deepViblyHz =
        SettingEntry(
            key = "home.deep_flow",
            title = R.string.deep_viblyhz_mode_title,
            summary = R.string.deep_viblyhz_mode_subtitle,
            section = R.string.settings_viblyhz_engine_header,
            destination = home,
        )
    val deepViblyHzDuration =
        SettingEntry(
            key = "home.deep_flow_duration",
            title = R.string.deep_viblyhz_expire_duration_title,
            section = R.string.settings_viblyhz_engine_header,
            destination = home,
        )
    val deepViblyHzHistory =
        SettingEntry(
            key = "home.deep_flow_history",
            title = R.string.deep_viblyhz_save_history_title,
            summary = R.string.deep_viblyhz_save_history_subtitle,
            section = R.string.settings_viblyhz_engine_header,
            destination = home,
        )
    val deepViblyHzScrobble =
        SettingEntry(
            key = "home.deep_flow_scrobble",
            title = R.string.deep_viblyhz_scrobble_title,
            summary = R.string.deep_viblyhz_scrobble_subtitle,
            section = R.string.settings_viblyhz_engine_header,
            destination = home,
        )
    val deepViblyHzOnSearch =
        SettingEntry(
            key = "home.deep_flow_on_search",
            title = R.string.deep_viblyhz_on_search_title,
            summary = R.string.deep_viblyhz_on_search_subtitle,
            section = R.string.settings_viblyhz_engine_header,
            destination = home,
        )
    val checkForUpdates =
        SettingEntry(
            key = "home.updates",
            title = R.string.check_for_updates,
            summary = R.string.check_for_updates_subtitle,
            section = R.string.settings_header_about,
            destination = home,
            availability = SettingAvailability.GithubOnly,
        )
    /** The persona card is found through Your taste's own destination entry, not listed twice. */
    val all = listOf(deepViblyHz, deepViblyHzDuration, deepViblyHzHistory, deepViblyHzScrobble, deepViblyHzOnSearch, checkForUpdates)
}
