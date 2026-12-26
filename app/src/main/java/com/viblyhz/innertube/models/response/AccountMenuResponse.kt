package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import com.viblyhz.innertube.models.AccountInfo
import com.viblyhz.innertube.models.Runs
import com.viblyhz.innertube.models.Thumbnails
import com.viblyhz.innertube.models.Thumbnail
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.AccountMenuResponse")
data class AccountMenuResponse(
    val actions: List<Action>,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Action")
    data class Action(
        val openPopupAction: OpenPopupAction,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.OpenPopupAction")
        data class OpenPopupAction(
            val popup: Popup,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Popup")
            data class Popup(
                val multiPageMenuRenderer: MultiPageMenuRenderer,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.MultiPageMenuRenderer")
                data class MultiPageMenuRenderer(
                    val header: Header?,
                ) {
                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Header")
                    data class Header(
                        val activeAccountHeaderRenderer: ActiveAccountHeaderRenderer,
                    ) {
                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.ActiveAccountHeaderRenderer")
                        data class ActiveAccountHeaderRenderer(
                            val accountName: Runs,
                            val email: Runs?,
                            val channelHandle: Runs?,
                            val accountPhoto: Thumbnails,
                        ) {
                            fun toAccountInfo() =
                                AccountInfo(
                                    name = accountName.runs!!.first().text,
                                    email = email?.runs?.first()?.text,
                                    channelHandle = channelHandle?.runs?.first()?.text,
                                    thumbnailUrl = accountPhoto.thumbnails.lastOrNull()?.url,
                                )
                        }
                    }
                }
            }
        }
    }
}
