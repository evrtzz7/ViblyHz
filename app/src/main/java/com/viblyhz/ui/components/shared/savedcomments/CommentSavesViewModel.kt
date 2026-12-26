package com.viblyhz.ui.components.shared.savedcomments

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import com.viblyhz.data.comments.SavedComment
import com.viblyhz.data.comments.SavedCommentTarget
import com.viblyhz.data.comments.SavedCommentsRepository
import com.viblyhz.data.model.Comment
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Saves and forgets comments for every surface that shows them, outliving the sheet the tap came from. */
@HiltViewModel
class CommentSavesViewModel
    @Inject
    constructor(
        private val savedComments: SavedCommentsRepository,
    ) : ViewModel() {
        private val _openTarget = MutableStateFlow<String?>(null)

        /** The video, Short or post whose comments should open on Saved once it is on screen. */
        val openTarget: StateFlow<String?> = _openTarget.asStateFlow()

        fun openOnSaved(targetId: String) {
            _openTarget.value = targetId
        }

        fun onOpenedOnSaved() {
            _openTarget.value = null
        }

        fun savedFor(targetId: String): Flow<List<SavedComment>> = savedComments.observeFor(targetId)

        fun toggle(
            comment: Comment,
            target: SavedCommentTarget,
            onFirstSave: () -> Unit,
        ) {
            viewModelScope.launch { if (savedComments.toggle(comment, target)) onFirstSave() }
        }
    }

/** The activity's one [CommentSavesViewModel]: the player, Shorts and posts all save through it. */
@Composable
internal fun sharedCommentSavesViewModel(): CommentSavesViewModel {
    val activity = LocalContext.current as? ComponentActivity
    return if (activity != null) hiltViewModel(activity) else hiltViewModel()
}
