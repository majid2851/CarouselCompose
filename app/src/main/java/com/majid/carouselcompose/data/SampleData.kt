package com.majid.carouselcompose.data

import com.majid.carousel.model.CarouselItem

/**
 * Demo content. Images are fetched from picsum.photos so the sample works out of
 * the box without bundling large drawables. Swap these for your own
 * [CarouselItem]s (local `imageRes` or remote `imageUrl`).
 */
object SampleData {

    private data class Seed(val seed: String, val title: String, val subtitle: String)

    private val seeds = listOf(
        Seed("mountains", "Alpine Peaks", "Chase the horizon"),
        Seed("forest", "Deep Forest", "Breathe the wild"),
        Seed("ocean", "Endless Ocean", "Ride the tide"),
        Seed("desert", "Golden Dunes", "Where silence lives"),
        Seed("city", "Neon City", "Never sleeps"),
        Seed("aurora", "Northern Lights", "Dance of colors"),
        Seed("canyon", "Red Canyon", "Carved by time"),
        Seed("lake", "Mirror Lake", "Perfect stillness"),
    )

    val items: List<CarouselItem> = seeds.mapIndexed { index, seed ->
        CarouselItem(
            id = index,
            title = seed.title,
            subtitle = seed.subtitle,
            imageUrl = "https://picsum.photos/seed/${seed.seed}/900/1200",
            contentDescription = seed.title,
        )
    }
}
