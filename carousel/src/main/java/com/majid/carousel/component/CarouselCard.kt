package com.majid.carousel.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.majid.carousel.core.CarouselDefaults
import com.majid.carousel.model.CarouselItem

/**
 * A polished, reusable slide surface: a clipped, rounded container that hosts a
 * caller-provided [image] and paints a bottom gradient scrim with the item's
 * [CarouselItem.title] / [CarouselItem.subtitle] on top.
 *
 * The image is supplied as a slot so the library stays independent of any image
 * loading library — pass an `Image(painterResource(...))`, a Coil
 * `AsyncImage`, Glide, or anything else.
 *
 * @param item Data used for the text overlay and accessibility.
 * @param showOverlay When `false`, only the image is rendered (no scrim/text).
 * @param image The actual image content, sized to fill the card.
 */
@Composable
fun CarouselCard(
    item: CarouselItem,
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = CarouselDefaults.Shape,
    showOverlay: Boolean = true,
    image: @Composable () -> Unit,
) {
    Box(
        modifier = modifier.clip(shape),
        contentAlignment = Alignment.BottomStart,
    ) {
        Box(Modifier.fillMaxSize()) { image() }

        if (showOverlay && (item.title.isNotEmpty() || item.subtitle.isNotEmpty())) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.55f to Color.Transparent,
                            1f to Color.Black.copy(alpha = 0.75f),
                        )
                    )
            )
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                if (item.title.isNotEmpty()) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (item.subtitle.isNotEmpty()) {
                    Text(
                        text = item.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}
