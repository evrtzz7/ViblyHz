package com.viblyhz.innertube.models.body

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.body.EditPlaylistBody")
data class EditPlaylistBody(
    val context: Context,
    val playlistId: String,
    val actions: List<Action>
)

@Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action")
sealed class Action {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.AddVideoAction")
    data class AddVideoAction(
        val action: String = "ACTION_ADD_VIDEO",
        val addedVideoId: String
    ) : Action()

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.AddPlaylistAction")
    data class AddPlaylistAction(
        val action: String = "ACTION_ADD_PLAYLIST",
        val addedFullListId: String
    ) : Action()

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.MoveVideoAction")
    data class MoveVideoAction(
        val action: String = "ACTION_MOVE_VIDEO_BEFORE",
        val setVideoId: String,
        val movedSetVideoIdSuccessor: String?
    ) : Action()

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.RemoveVideoAction")
    data class RemoveVideoAction(
        val action: String = "ACTION_REMOVE_VIDEO",
        val setVideoId: String,
        val removedVideoId: String
    ) : Action()

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.RenamePlaylistAction")
    data class RenamePlaylistAction(
        val action: String = "ACTION_SET_PLAYLIST_NAME",
        val playlistName: String
    ) : Action()

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.SetCustomThumbnailAction")
    data class SetCustomThumbnailAction(
        val action: String = "ACTION_SET_CUSTOM_THUMBNAIL",
        val addedCustomThumbnail: AddedCustomThumbnail
    ) : Action() {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.AddedCustomThumbnail")
        data class AddedCustomThumbnail(
            val imageKey: ImageKey = ImageKey(
                name = "studio_square_thumbnail",
                type = "PLAYLIST_IMAGE_TYPE_CUSTOM_THUMBNAIL"
            ),
            val playlistScottyEncryptedBlobId: String
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.ImageKey")
            data class ImageKey(
                val name: String,
                val type: String
            )
        }
    }

    @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.RemoveCustomThumbnailAction")
    data class RemoveCustomThumbnailAction(
        val action: String = "ACTION_REMOVE_CUSTOM_THUMBNAIL",
        val deletedCustomThumbnail: DeletedCustomThumbnail = DeletedCustomThumbnail()
    ) : Action() {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.body.Action.DeletedCustomThumbnail")
        data class DeletedCustomThumbnail(
            val name: String = "studio_square_thumbnail",
            val type: String = "PLAYLIST_IMAGE_TYPE_CUSTOM_THUMBNAIL"
        )
    }
}
