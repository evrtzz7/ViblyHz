package com.viblyhz.ui.screens.settings.index

import com.viblyhz.R
import com.viblyhz.ui.components.settings.SettingEntry
import com.viblyhz.ui.components.settings.SettingsDestination
import com.viblyhz.widget.core.ViblyHzWidgetEntry
import com.viblyhz.widget.core.ViblyHzWidgets

internal object WidgetsIndex {
    fun entryFor(widget: ViblyHzWidgetEntry) =
        SettingEntry(
            key = "widgets.${widget.id}",
            title = widget.label,
            summary = widget.description,
            section = R.string.settings_widgets_add_header,
            keywords = R.string.settings_keywords_widgets,
            destination = SettingsDestination.WIDGETS,
        )

    val all = ViblyHzWidgets.catalog.map(::entryFor)
}
