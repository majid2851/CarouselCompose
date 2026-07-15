# Carousel Compose

A complete, production-ready collection of **Jetpack Compose carousels** — from the
official Material 3 layouts to premium custom effects (3D cover-flow, scale-focus,
card-stack, endless auto-play, and full-screen vertical). Drop the `:carousel`
module into any project and ship beautiful carousels in minutes.

<p align="center">
  <em>8 carousels · 1 tiny module · zero required third-party dependencies</em>
</p>

---

## Features

| Carousel | Description |
|----------|-------------|
| **MultiBrowseCarousel** | Material 3 layout with differently sized items for scanning many at once. |
| **UncontainedCarousel** | Material 3 layout with uniform items that flow past the screen edge. |
| **HeroCarousel** | One large focus item with a small peek of the next; side items scale down. |
| **ScaleCarousel** | Centered item grows into focus while neighbours scale and fade. |
| **CoverFlowCarousel** | 3D "cover-flow": side items rotate around the Y axis for depth. |
| **CardStackCarousel** | A fanned deck of cards; the front card leads the stack. |
| **LoopCarousel** | Endless, self-advancing banner that pauses on touch, with indicators. |
| **FullScreenCarousel** | Vertical, edge-to-edge slides with parallax (stories/reels style). |

Plus shared building blocks:

- `CarouselItem` — a generic, immutable slide model (local `imageRes` **or** remote `imageUrl`).
- `CarouselCard` — a polished, image-library-agnostic slide surface with a gradient scrim + title/subtitle overlay.
- `CarouselIndicator` — animated **dots** or **worm/pill** page indicators that work with looping pagers.
- `AutoScrollEffect` — auto-play that pauses while the user interacts and resets on manual swipes.

## Project structure

```
CarouselCompose/
├── carousel/   ← the reusable library module (share this!)
│   └── com.majid.carousel
│       ├── model/       CarouselItem
│       ├── core/        AutoScroll, LoopingPager, PagerTransforms, CarouselDefaults
│       ├── indicator/   CarouselIndicator
│       └── component/   MultiBrowse, Uncontained, Hero, Scale, CoverFlow, CardStack, Loop, FullScreen, CarouselCard
└── app/        ← demo showcase app (one screen per carousel)
```

## Requirements

- Android Studio (Koala or newer recommended)
- Android Gradle Plugin 8.5+, Gradle 8.9, **JDK 17**
- `minSdk 24`, `compileSdk 34`
- Kotlin 2.0 with the Compose compiler plugin

## Getting started

1. Open the project in Android Studio and let it sync.
2. Run the `app` module to browse all 8 carousels.
3. To reuse the library in your own app, copy the `:carousel` module (or publish it)
   and add it to your `settings.gradle.kts` / dependencies:

```kotlin
// settings.gradle.kts
include(":carousel")

// app/build.gradle.kts
dependencies {
    implementation(project(":carousel"))
}
```

## Usage

### 1. Model your data

```kotlin
val items = listOf(
    CarouselItem(id = 0, title = "Alpine Peaks", imageUrl = "https://…"),
    CarouselItem(id = 1, title = "Deep Forest", imageRes = R.drawable.forest),
)
```

### 2. Pick a carousel

Every custom carousel exposes a `content` slot so you can render the image with
**any** loader (Coil, Glide, `painterResource`, …). `CarouselCard` gives you a
ready-made card with a gradient title overlay.

```kotlin
HeroCarousel(items = items) { item ->
    CarouselCard(item = item, modifier = Modifier.fillMaxSize()) {
        AsyncImage(model = item.imageUrl, contentDescription = item.contentDescription)
    }
}
```

Auto-play + indicators are built in:

```kotlin
LoopCarousel(
    items = items,
    autoPlay = true,
    autoPlayIntervalMillis = 3_000L,
) { item ->
    CarouselCard(item = item, modifier = Modifier.fillMaxSize()) {
        AsyncImage(model = item.imageUrl, contentDescription = item.contentDescription)
    }
}
```

### 3. Material 3 carousels

These wrap the official components and expose the `CarouselItemScope`, so you can
use `Modifier.maskClip(...)` for the signature Material masking animation:

```kotlin
MultiBrowseCarousel(items = items) { item ->
    Box(Modifier.height(220.dp).maskClip(MaterialTheme.shapes.extraLarge)) {
        AsyncImage(model = item.imageUrl, contentDescription = item.contentDescription)
    }
}
```

### 4. Standalone indicator

```kotlin
val pagerState = rememberPagerState { items.size }
CarouselIndicator(
    pagerState = pagerState,
    itemCount = items.size,
    style = IndicatorStyle.Worm,
)
```

## Notes on the demo app

- Sample images are loaded from [picsum.photos](https://picsum.photos) via **Coil**,
  so the demo needs the `INTERNET` permission (already declared). The `:carousel`
  library itself has **no** networking or image-loading dependency.
- Colors follow Material 3 and support dynamic color on Android 12+.

## License

Released under the MIT License. Feel free to use it in your own projects.
