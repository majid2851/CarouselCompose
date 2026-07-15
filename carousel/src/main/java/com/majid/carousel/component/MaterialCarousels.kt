package com.majid.carousel.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalMultiBrowseCarousel
import androidx.compose.material3.HorizontalUncontainedCarousel
import androidx.compose.material3.carousel.CarouselItemScope
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.majid.carousel.core.CarouselDefaults
import com.majid.carousel.model.CarouselItem

/**
 * Thin, opinionated wrapper around Material 3's [HorizontalMultiBrowseCarousel].
 *
 * A multi-browse carousel shows several differently sized items at once and is
 * ideal for letting users scan through many pieces of content (e.g. a photo
 * gallery). Items are automatically masked with rounded corners.
 *
 * @param items The slides to display.
 * @param preferredItemWidth The ideal width; the component fits as many items as
 *   possible around this value.
 * @param itemContent Renders each slide. Apply [CarouselItemScope.maskClip] to
 *   images so they clip to the carousel's animated mask.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MultiBrowseCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    preferredItemWidth: Dp = 200.dp,
    itemSpacing: Dp = CarouselDefaults.ItemSpacing,
    contentPadding: Dp = CarouselDefaults.ContentPadding,
    itemContent: @Composable CarouselItemScope.(item: CarouselItem) -> Unit,
) {
    HorizontalMultiBrowseCarousel(
        state = rememberCarouselState { items.size },
        modifier = modifier.fillMaxWidth().wrapContentHeight(),
        preferredItemWidth = preferredItemWidth,
        itemSpacing = itemSpacing,
        contentPadding = PaddingValues(horizontal = contentPadding),
    ) { index ->
        itemContent(items[index])
    }
}

/**
 * Thin, opinionated wrapper around Material 3's [HorizontalUncontainedCarousel].
 *
 * Unlike multi-browse, every item keeps the exact same [itemWidth] and the last
 * visible item simply flows past the screen edge without being clipped to a
 * smaller mask — great when you want uniform, predictable card sizes.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UncontainedCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    itemWidth: Dp = 220.dp,
    itemSpacing: Dp = CarouselDefaults.ItemSpacing,
    contentPadding: Dp = CarouselDefaults.ContentPadding,
    itemContent: @Composable CarouselItemScope.(item: CarouselItem) -> Unit,
) {
    HorizontalUncontainedCarousel(
        state = rememberCarouselState { items.size },
        modifier = modifier.fillMaxWidth().wrapContentHeight(),
        itemWidth = itemWidth,
        itemSpacing = itemSpacing,
        contentPadding = PaddingValues(horizontal = contentPadding),
    ) { index ->
        itemContent(items[index])
    }
}
