package com.viblyhz.innertube.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.Menu")
data class Menu(
    val menuRenderer: MenuRenderer,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.MenuRenderer")
    data class MenuRenderer(
        val items: List<Item>?,
        val topLevelButtons: List<TopLevelButton>?,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.Item")
        data class Item(
            val menuNavigationItemRenderer: MenuNavigationItemRenderer?,
            val menuServiceItemRenderer: MenuServiceItemRenderer?,
            val toggleMenuServiceItemRenderer: ToggleMenuServiceRenderer?,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.MenuNavigationItemRenderer")
            data class MenuNavigationItemRenderer(
                val text: Runs,
                val icon: Icon,
                val navigationEndpoint: NavigationEndpoint,
            )

            @Serializable @SerialName("io.github.aedev.flow.innertube.models.MenuServiceItemRenderer")
            data class MenuServiceItemRenderer(
                val text: Runs,
                val icon: Icon,
                val serviceEndpoint: NavigationEndpoint,
            )

            @Serializable @SerialName("io.github.aedev.flow.innertube.models.ToggleMenuServiceRenderer")
            data class ToggleMenuServiceRenderer(
                val defaultIcon: Icon,
                val defaultServiceEndpoint: DefaultServiceEndpoint,
                val toggledServiceEndpoint: ToggledServiceEndpoint?,
            )
        }

        @Serializable @SerialName("io.github.aedev.flow.innertube.models.TopLevelButton")
        data class TopLevelButton(
            val buttonRenderer: ButtonRenderer?,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.ButtonRenderer")
            data class ButtonRenderer(
                val icon: Icon,
                val navigationEndpoint: NavigationEndpoint,
            )
        }
    }
}

fun Menu?.watchPlaylistEndpointFor(iconType: String): WatchEndpoint? =
    this
        ?.menuRenderer
        ?.items
        ?.firstOrNull { it.menuNavigationItemRenderer?.icon?.iconType == iconType }
        ?.menuNavigationItemRenderer
        ?.navigationEndpoint
        ?.watchPlaylistEndpoint
