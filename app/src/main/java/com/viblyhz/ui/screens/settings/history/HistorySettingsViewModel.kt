package com.viblyhz.ui.screens.settings.history

import dagger.hilt.android.lifecycle.HiltViewModel
import com.viblyhz.data.local.PlayerPreferences
import com.viblyhz.data.local.SearchHistoryRepository
import com.viblyhz.data.stats.VideoStatsRecorder
import com.viblyhz.ui.screens.settings.SettingsViewModel
import javax.inject.Inject

@HiltViewModel
class HistorySettingsViewModel
    @Inject
    constructor(
        private val repository: SearchHistoryRepository,
        private val videoStats: VideoStatsRecorder,
        private val playerPreferences: PlayerPreferences,
    ) : SettingsViewModel() {
        val watchHistoryPaused = playerPreferences.watchHistoryPaused.asState(false)
        val historyEnabled = repository.isSearchHistoryEnabledViblyHz().asState(true)
        val suggestionsEnabled = repository.isSearchSuggestionsEnabledViblyHz().asState(true)
        val maxSize = repository.getMaxHistorySizeViblyHz().asState(DEFAULT_MAX_SIZE)
        val autoDelete = repository.isAutoDeleteHistoryEnabledViblyHz().asState(false)
        val retentionDays = repository.getHistoryRetentionDaysViblyHz().asState(DEFAULT_RETENTION_DAYS)

        fun setHistoryEnabled(value: Boolean) =
            write {
                repository.setSearchHistoryEnabled(value)
                if (!value) videoStats.onSearchHistoryCleared()
            }

        fun setWatchHistoryPaused(value: Boolean) = write { playerPreferences.setWatchHistoryPaused(value) }

        fun setSuggestionsEnabled(value: Boolean) = write { repository.setSearchSuggestionsEnabled(value) }

        fun setMaxSize(value: Int) = write { repository.setMaxHistorySize(value) }

        fun setAutoDelete(value: Boolean) = write { repository.setAutoDeleteHistory(value) }

        fun setRetentionDays(value: Int) = write { repository.setHistoryRetentionDays(value) }

        fun clear() =
            write {
                repository.clearSearchHistory()
                videoStats.onSearchHistoryCleared()
            }

        private companion object {
            const val DEFAULT_MAX_SIZE = 50
            const val DEFAULT_RETENTION_DAYS = 90
        }
    }
