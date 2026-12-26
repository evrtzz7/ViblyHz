package com.viblyhz.ui.screens.library

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.QueuePlayNext
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import com.viblyhz.R
import com.viblyhz.data.localmedia.LocalMediaItem
import com.viblyhz.ui.components.shared.ViblyHzSelectionAction
import com.viblyhz.ui.components.shared.ViblyHzSelectionToolbar

/**
 * The selected ids still on screen: a filter or search that hides a file drops it from the
 * selection too, so the count and the actions cover the same files. Unchanged, it is [selected] itself.
 */
internal fun visibleSelection(
    selected: Set<String>,
    items: List<LocalMediaItem>,
): Set<String> {
    if (selected.isEmpty()) return selected
    val shown = items.mapTo(HashSet()) { it.mediaId }
    return if (shown.containsAll(selected)) selected else selected.intersect(shown)
}

@Composable
internal fun LocalSelectionToolbar(
    visible: Boolean,
    selected: List<LocalMediaItem>,
    onAddToQueue: (List<LocalMediaItem>) -> Unit,
    onShare: (List<LocalMediaItem>) -> Unit,
    onHide: (List<LocalMediaItem>) -> Unit,
    onDelete: (List<LocalMediaItem>) -> Unit,
    modifier: Modifier = Modifier,
) {
    ViblyHzSelectionToolbar(
        visible = visible,
        summary = pluralStringResource(R.plurals.selected_count_template, selected.size, selected.size),
        actions =
            listOf(
                ViblyHzSelectionAction(Icons.Outlined.QueuePlayNext, stringResource(R.string.add_to_queue)) { onAddToQueue(selected) },
                ViblyHzSelectionAction(Icons.Outlined.Share, stringResource(R.string.share)) { onShare(selected) },
                ViblyHzSelectionAction(Icons.Outlined.VisibilityOff, stringResource(R.string.local_action_hide)) { onHide(selected) },
                ViblyHzSelectionAction(Icons.Outlined.Delete, stringResource(R.string.action_delete)) { onDelete(selected) },
            ),
        modifier = modifier,
    )
}
