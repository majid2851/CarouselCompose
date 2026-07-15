package com.majid.carouselcompose.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import com.majid.carousel.model.CarouselItem

/**
 * Renders a [CarouselItem]'s image, transparently handling both remote URLs
 * (via Coil's [AsyncImage]) and bundled drawables. Always crops to fill.
 */
@Composable
fun DemoImage(
    item: CarouselItem,
    modifier: Modifier = Modifier,
) {
    when {
        item.imageUrl != null -> {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(item.imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = item.contentDescription,
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )
        }

        item.imageRes != null -> {
            Image(
                painter = painterResource(id = item.imageRes!!),
                contentDescription = item.contentDescription,
                contentScale = ContentScale.Crop,
                modifier = modifier.fillMaxSize(),
            )
        }
    }
}
