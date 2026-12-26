package com.viblyhz.ui.screens.settings.home

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import com.viblyhz.BuildConfig
import com.viblyhz.data.local.PlayerPreferences
import com.viblyhz.data.recommendation.ViblyHzNeuroEngine
import com.viblyhz.data.recommendation.ViblyHzPersona
import com.viblyhz.data.update.AppRelease
import com.viblyhz.data.update.UpdateRepository
import com.viblyhz.player.DeepViblyHzManager
import com.viblyhz.ui.components.shared.DeepViblyHzState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/** The update check the settings list runs on request; github builds only. */
sealed interface UpdateCheckState {
    data object Idle : UpdateCheckState

    data object Checking : UpdateCheckState

    data object UpToDate : UpdateCheckState

    data object Failed : UpdateCheckState

    data class Available(
        val release: AppRelease,
    ) : UpdateCheckState
}

@HiltViewModel
class SettingsHomeViewModel
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
        private val playerPreferences: PlayerPreferences,
        private val updates: UpdateRepository,
        private val savedState: SavedStateHandle,
    ) : ViewModel() {
        /** The search text; kept here so it outlives the list pane while a result's page covers it. */
        var query by mutableStateOf(savedState.get<String>(KEY_QUERY).orEmpty())
            private set

        fun updateQuery(value: String) {
            query = value
            savedState[KEY_QUERY] = value
        }

        val deepViblyHz: StateFlow<DeepViblyHzState> =
            combine(
                playerPreferences.deepViblyHzActive,
                playerPreferences.deepViblyHzActivatedAt,
                playerPreferences.deepViblyHzExpireHours,
                playerPreferences.deepViblyHzSaveToHistory,
                playerPreferences.deepViblyHzScrobble,
            ) { active, activatedAt, expireHours, saveToHistory, scrobble ->
                DeepViblyHzState(active, activatedAt, expireHours, saveToHistory, scrobble)
            }.combine(playerPreferences.deepViblyHzOnSearch) { state, onSearch ->
                state.copy(showOnSearch = onSearch)
            }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DeepViblyHzState())

        private val _persona = MutableStateFlow<ViblyHzPersona?>(null)
        val persona: StateFlow<ViblyHzPersona?> = _persona.asStateFlow()

        private val _updateCheck = MutableStateFlow<UpdateCheckState>(UpdateCheckState.Idle)
        val updateCheck: StateFlow<UpdateCheckState> = _updateCheck.asStateFlow()

        init {
            refreshPersona()
        }

        /** Re-reads the persona; the engine exposes no stream, so the list refreshes it when shown. */
        fun refreshPersona() {
            viewModelScope.launch {
                _persona.value = runCatching { ViblyHzNeuroEngine.getPersona(ViblyHzNeuroEngine.getBrainSnapshot()) }.getOrNull()
            }
        }

        fun setDeepViblyHzEnabled(enabled: Boolean) {
            viewModelScope.launch { DeepViblyHzManager.setEnabled(context, enabled) }
        }

        fun setDeepViblyHzExpireHours(hours: Int) {
            viewModelScope.launch { playerPreferences.setDeepViblyHzExpireHours(hours) }
        }

        fun setDeepViblyHzSaveToHistory(enabled: Boolean) {
            viewModelScope.launch { playerPreferences.setDeepViblyHzSaveToHistory(enabled) }
        }

        fun setDeepViblyHzScrobble(enabled: Boolean) {
            viewModelScope.launch { playerPreferences.setDeepViblyHzScrobble(enabled) }
        }

        fun setDeepViblyHzOnSearch(enabled: Boolean) {
            viewModelScope.launch { playerPreferences.setDeepViblyHzOnSearch(enabled) }
        }

        fun checkForUpdates() {
            if (!BuildConfig.UPDATER_ENABLED || _updateCheck.value == UpdateCheckState.Checking) return
            _updateCheck.value = UpdateCheckState.Checking
            viewModelScope.launch {
                val result =
                    runCatching { updates.fetch() }
                        .fold(
                            onSuccess = { info -> info?.let { UpdateCheckState.Available(it) } ?: UpdateCheckState.UpToDate },
                            onFailure = { UpdateCheckState.Failed },
                        )
                _updateCheck.value = result
            }
        }

        fun consumeUpdateCheck() {
            _updateCheck.update { if (it == UpdateCheckState.Checking) it else UpdateCheckState.Idle }
        }

        private companion object {
            const val STOP_TIMEOUT_MS = 5_000L
            const val KEY_QUERY = "settings_search_query"
        }
    }
