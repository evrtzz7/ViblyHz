package com.viblyhz.ui.screens.music

import com.viblyhz.data.local.PlaylistRepository
import com.viblyhz.data.music.model.PlaylistDetails
import com.viblyhz.ui.screens.music.collection.toStoredVideo

/** Saves an album or playlist to the library with its tracks, so it plays offline from the library. */
internal suspend fun PlaylistRepository.saveMusicCollection(details: PlaylistDetails) {
    saveExternalPlaylist(
        id = details.id,
        name = details.title,
        description = details.description.orEmpty(),
        thumbnailUrl = details.thumbnailUrl,
        isMusic = true,
        videos = details.tracks.map { it.toStoredVideo() },
    )
}
