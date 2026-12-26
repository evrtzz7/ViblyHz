package com.viblyhz.ui.screens.sync.linked

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.viblyhz.R
import com.viblyhz.ui.components.shared.ViblyHzSheetHeader
import com.viblyhz.ui.components.shared.ViblyHzSwitchRow
import com.viblyhz.ui.components.shared.quickactions.QuickActionRow
import com.viblyhz.ui.components.shared.quickactions.QuickActionsGroup
import com.viblyhz.ui.components.shared.quickactions.QuickActionsSheet
import com.viblyhz.ui.screens.sync.COLLECTION_KEYS
import com.viblyhz.ui.screens.sync.collectionDescription
import com.viblyhz.ui.screens.sync.collectionIcon
import com.viblyhz.ui.screens.sync.collectionLabel

/** A switch per collection: off leaves it out of what this device sends and takes in. */
@Composable
internal fun LinkedSyncChoiceSheet(
    leftOut: Set<String>,
    onLeftOut: (Set<String>) -> Unit,
    onDismiss: () -> Unit,
) {
    QuickActionsSheet(onDismiss = onDismiss, expandFully = true) {
        ViblyHzSheetHeader(
            title = stringResource(R.string.linked_sync_choice),
            subtitle = stringResource(R.string.linked_sync_choice_body),
            onClose = null,
            showDragHandle = false,
            dividerAlpha = null,
        )
        QuickActionsGroup(
            title = null,
            rows =
                COLLECTION_KEYS.map { key ->
                    QuickActionRow(key) { shape ->
                        ViblyHzSwitchRow(
                            title = collectionLabel(key),
                            checked = key !in leftOut,
                            onCheckedChange = { on -> onLeftOut(if (on) leftOut - key else leftOut + key) },
                            supportingText = collectionDescription(key),
                            leadingIcon = collectionIcon(key),
                            shape = shape,
                        )
                    }
                },
        )
    }
}
