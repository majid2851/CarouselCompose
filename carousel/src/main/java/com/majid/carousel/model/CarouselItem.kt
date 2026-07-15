package com.majid.carousel.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

/**
 * A generic, immutable data holder describing a single slide inside any of the
 * carousels shipped with this library.
 *
 * The model deliberately supports two image sources so it works both with local
 * bundled drawables ([imageRes]) and remote/URL based images ([imageUrl]) that
 * you load with Coil, Glide, etc. Provide whichever one fits your use-case.
 *
 * @param id Stable, unique identifier. Used as the Compose `key` so slides keep
 *   their state and animate correctly when the list changes.
 * @param title Optional headline shown on overlays.
 * @param subtitle Optional supporting text shown on overlays.
 * @param imageUrl Optional remote image URL.
 * @param imageRes Optional local drawable resource id.
 * @param contentDescription Accessibility description announced by TalkBack.
 */
@Immutable
data class CarouselItem(
    val id: Int,
    val title: String = "",
    val subtitle: String = "",
    val imageUrl: String? = null,
    @DrawableRes val imageRes: Int? = null,
    val contentDescription: String = title,
)
