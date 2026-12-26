package com.viblyhz.ui.screens.settings.appearance.player

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.viblyhz.R
import com.viblyhz.data.local.LyricsBackgroundStyle
import com.viblyhz.data.local.LyricsGlow
import com.viblyhz.ui.components.musicplayer.lyrics.LyricsAlignments
import com.viblyhz.ui.components.musicplayer.lyrics.lyricsAlignmentLabel
import com.viblyhz.ui.components.musicplayer.lyrics.lyricsAnimationLabel
import com.viblyhz.ui.components.musicplayer.lyrics.lyricsBackgroundLabel
import com.viblyhz.ui.components.musicplayer.lyrics.lyricsColourLabel
import com.viblyhz.ui.components.musicplayer.lyrics.lyricsGlowLabel
import com.viblyhz.ui.components.settings.SettingsListScope
import com.viblyhz.ui.components.settings.choice
import com.viblyhz.ui.components.settings.switch
import com.viblyhz.ui.components.settings.toggleGroup
import com.viblyhz.ui.components.shared.ViblyHzToggleOption
import com.viblyhz.ui.screens.settings.index.PlayerAppearanceIndex

/** The choices the lyrics group offers, resolved once per screen. */
@Immutable
internal class LyricsLookOptions(
    val glow: List<ViblyHzToggleOption<LyricsGlow>>,
    val background: List<ViblyHzToggleOption<LyricsBackgroundStyle>>,
    val alignment: List<ViblyHzToggleOption<String>>,
)

@Composable
internal fun rememberLyricsLookOptions(): LyricsLookOptions =
    LyricsLookOptions(
        glow = LyricsGlow.entries.map { ViblyHzToggleOption(it, stringResource(lyricsGlowLabel(it))) },
        background = LyricsBackgroundStyle.entries.map { ViblyHzToggleOption(it, stringResource(lyricsBackgroundLabel(it))) },
        alignment = LyricsAlignments.map { ViblyHzToggleOption(it, stringResource(lyricsAlignmentLabel(it))) },
    )

/** How synced lyrics look and move, beside the music player's other looks. */
internal fun SettingsListScope.lyricsLookGroup(
    viewModel: PlayerAppearanceViewModel,
    options: LyricsLookOptions,
    onAnimationClick: () -> Unit,
    onColourClick: () -> Unit,
) = group(key = "player_appearance.lyrics", header = R.string.settings_section_lyrics) {
    choice(PlayerAppearanceIndex.lyricsAnimation, onClick = onAnimationClick) {
        val style by viewModel.lyricsAnimationStyle.collectAsStateWithLifecycle()
        stringResource(lyricsAnimationLabel(style))
    }
    choice(PlayerAppearanceIndex.lyricsColour, onClick = onColourClick) {
        val colour by viewModel.lyricsColour.collectAsStateWithLifecycle()
        stringResource(lyricsColourLabel(colour))
    }
    toggleGroup(PlayerAppearanceIndex.lyricsGlow, options.glow, viewModel.lyricsGlow, viewModel::setLyricsGlow)
    switch(PlayerAppearanceIndex.lyricsBlurOtherLines, viewModel.lyricsBlurOtherLines, viewModel::setLyricsBlurOtherLines)
    toggleGroup(PlayerAppearanceIndex.lyricsBackground, options.background, viewModel.lyricsBackground, viewModel::setLyricsBackground)
    toggleGroup(PlayerAppearanceIndex.lyricsAlignment, options.alignment, viewModel.lyricsTextAlign, viewModel::setLyricsTextAlign)
}
