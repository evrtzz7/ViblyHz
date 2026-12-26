package com.viblyhz.ui.components.shorts

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AudioFile
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.HighQuality
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.NotInterested
import androidx.compose.material.icons.rounded.SwipeVertical
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import com.viblyhz.R
import com.viblyhz.ui.components.shared.ViblyHzNavRow
import com.viblyhz.ui.components.shared.ViblyHzRowGroup
import com.viblyhz.ui.components.shared.ViblyHzSectionHeader
import com.viblyhz.ui.components.shared.ViblyHzSwitchRow
import com.viblyhz.ui.components.shared.viblyhzRowGroupShape
import com.viblyhz.ui.components.shared.playbackSpeedLabel

private const val THIS_SHORT_ROWS = 5
private const val VIDEO_ROWS = 2
private const val PLAYBACK_ROWS = 2

/** The sheet's first page: what to do with this Short, then the player's settings by group. */
@Composable
internal fun ShortsSettingsMainPage(
    settings: ShortsReelSettings,
    onWantMore: () -> Unit,
    onNotInterested: () -> Unit,
    onBlockChannel: () -> Unit,
    onDownload: () -> Unit,
    onDescription: () -> Unit,
    onQuality: () -> Unit,
    onSpeed: () -> Unit,
    onPlaybackMode: () -> Unit,
    onAudio: () -> Unit,
    captionLabel: String,
    onCaptions: () -> Unit,
    onAmbientModeToggle: (Boolean) -> Unit,
) {
    ViblyHzSectionHeader(stringResource(R.string.shorts_settings_this_short))
    ViblyHzRowGroup {
        ViblyHzNavRow(
            leadingIcon = Icons.Rounded.ThumbUp,
            title = stringResource(R.string.action_want_more),
            shape = viblyhzRowGroupShape(0, THIS_SHORT_ROWS),
            onClick = onWantMore,
        )
        ViblyHzNavRow(
            leadingIcon = Icons.Rounded.NotInterested,
            title = stringResource(R.string.action_not_interested),
            shape = viblyhzRowGroupShape(1, THIS_SHORT_ROWS),
            onClick = onNotInterested,
        )
        ViblyHzNavRow(
            leadingIcon = Icons.Rounded.Block,
            title = stringResource(R.string.dont_show_channel),
            supportingText = stringResource(R.string.dont_show_channel_desc),
            shape = viblyhzRowGroupShape(2, THIS_SHORT_ROWS),
            onClick = onBlockChannel,
        )
        ViblyHzNavRow(
            leadingIcon = Icons.Filled.Download,
            title = stringResource(R.string.download_video),
            shape = viblyhzRowGroupShape(3, THIS_SHORT_ROWS),
            onClick = onDownload,
        )
        ViblyHzNavRow(
            leadingIcon = Icons.Rounded.Description,
            title = stringResource(R.string.description),
            shape = viblyhzRowGroupShape(4, THIS_SHORT_ROWS),
            onClick = onDescription,
        )
    }

    ViblyHzSectionHeader(stringResource(R.string.video))
    ViblyHzRowGroup {
        ViblyHzNavRow(
            leadingIcon = Icons.Filled.HighQuality,
            title = stringResource(R.string.shorts_quality),
            shape = viblyhzRowGroupShape(0, VIDEO_ROWS),
            onClick = onQuality,
        )
        ViblyHzNavRow(
            leadingIcon = Icons.Filled.ClosedCaption,
            title = stringResource(R.string.captions),
            trailingText = captionLabel,
            shape = viblyhzRowGroupShape(1, VIDEO_ROWS),
            onClick = onCaptions,
        )
    }

    ViblyHzSectionHeader(stringResource(R.string.playback_header))
    ViblyHzRowGroup {
        ViblyHzNavRow(
            leadingIcon = Icons.Filled.Speed,
            title = stringResource(R.string.shorts_playback_speed),
            trailingText = playbackSpeedLabel(settings.playbackSpeed),
            shape = viblyhzRowGroupShape(0, PLAYBACK_ROWS),
            onClick = onSpeed,
        )
        ViblyHzNavRow(
            leadingIcon = Icons.Rounded.SwipeVertical,
            title = stringResource(R.string.shorts_playback_mode),
            supportingText = shortsModeLabel(settings.playbackMode, settings.autoScrollSeconds),
            shape = viblyhzRowGroupShape(1, PLAYBACK_ROWS),
            onClick = onPlaybackMode,
        )
    }

    ViblyHzSectionHeader(stringResource(R.string.audio_settings_title))
    ViblyHzRowGroup {
        ViblyHzNavRow(
            leadingIcon = Icons.Filled.AudioFile,
            title = stringResource(R.string.shorts_audio_track),
            shape = viblyhzRowGroupShape(0, 1),
            onClick = onAudio,
        )
    }

    ViblyHzSectionHeader(stringResource(R.string.player_settings_display))
    ViblyHzRowGroup {
        ViblyHzSwitchRow(
            leadingIcon = ImageVector.vectorResource(R.drawable.ic_ambient_mode),
            title = stringResource(R.string.player_settings_ambient_mode),
            checked = settings.ambientModeEnabled,
            shape = viblyhzRowGroupShape(0, 1),
            onCheckedChange = onAmbientModeToggle,
        )
    }
}
