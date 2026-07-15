package com.majid.carouselcompose.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesomeMotion
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.ViewCarousel
import androidx.compose.material.icons.outlined.ViewDay
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Every carousel demo available in the showcase. The [route] is used by
 * Navigation Compose; [title]/[description] populate the home list.
 */
enum class CarouselDestination(
    val route: String,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val fullScreen: Boolean = false,
) {
    MultiBrowse(
        route = "multi_browse",
        title = "Multi-browse",
        description = "Material 3 · differently sized items for scanning many at once",
        icon = Icons.Outlined.GridView,
    ),
    Uncontained(
        route = "uncontained",
        title = "Uncontained",
        description = "Material 3 · uniform items that flow past the screen edge",
        icon = Icons.Outlined.ViewDay,
    ),
    Hero(
        route = "hero",
        title = "Hero",
        description = "One large focus item with a peek of the next",
        icon = Icons.Outlined.Star,
    ),
    Scale(
        route = "scale",
        title = "Scale & Fade",
        description = "Centered item grows into focus while neighbours fade",
        icon = Icons.Outlined.ViewCarousel,
    ),
    CoverFlow(
        route = "cover_flow",
        title = "3D Cover Flow",
        description = "Side items rotate in 3D for a sense of depth",
        icon = Icons.Outlined.AutoAwesomeMotion,
    ),
    CardStack(
        route = "card_stack",
        title = "Card Stack",
        description = "A fanned deck; the front card leads the stack",
        icon = Icons.Outlined.Layers,
    ),
    Loop(
        route = "loop",
        title = "Auto-play Loop",
        description = "Endless, self-advancing banner with indicators",
        icon = Icons.Outlined.PlayCircle,
    ),
    FullScreen(
        route = "full_screen",
        title = "Full-screen",
        description = "Vertical, edge-to-edge slides with parallax",
        icon = Icons.Outlined.Fullscreen,
        fullScreen = true,
    );

    companion object {
        fun fromRoute(route: String?): CarouselDestination? =
            entries.firstOrNull { it.route == route }
    }
}
