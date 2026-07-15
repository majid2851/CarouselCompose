package com.majid.carouselcompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.majid.carousel.component.CardStackCarousel
import com.majid.carousel.component.CarouselCard
import com.majid.carousel.component.CoverFlowCarousel
import com.majid.carousel.component.FullScreenCarousel
import com.majid.carousel.component.HeroCarousel
import com.majid.carousel.component.LoopCarousel
import com.majid.carousel.component.MultiBrowseCarousel
import com.majid.carousel.component.ScaleCarousel
import com.majid.carousel.component.UncontainedCarousel
import com.majid.carouselcompose.data.SampleData
import com.majid.carouselcompose.navigation.CarouselDestination
import com.majid.carouselcompose.ui.components.DemoImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarouselDetailScreen(
    destination: CarouselDestination,
    onBack: () -> Unit,
) {
    if (destination.fullScreen) {
        FullScreenContent(onBack = onBack)
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(destination.title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = destination.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center,
            ) {
                CarouselForDestination(destination)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CarouselForDestination(destination: CarouselDestination) {
    val items = SampleData.items
    when (destination) {
        CarouselDestination.MultiBrowse -> MultiBrowseCarousel(items = items) { item ->
            Box(
                Modifier
                    .height(220.dp)
                    .maskClip(MaterialTheme.shapes.extraLarge),
            ) { DemoImage(item) }
        }

        CarouselDestination.Uncontained -> UncontainedCarousel(items = items) { item ->
            Box(
                Modifier
                    .height(220.dp)
                    .maskClip(MaterialTheme.shapes.extraLarge),
            ) { DemoImage(item) }
        }

        CarouselDestination.Hero -> HeroCarousel(items = items) { item ->
            CarouselCard(item = item, modifier = Modifier.fillMaxSize()) { DemoImage(item) }
        }

        CarouselDestination.Scale -> ScaleCarousel(items = items) { item ->
            CarouselCard(item = item, modifier = Modifier.fillMaxSize()) { DemoImage(item) }
        }

        CarouselDestination.CoverFlow -> CoverFlowCarousel(items = items) { item ->
            CarouselCard(item = item, modifier = Modifier.fillMaxSize()) { DemoImage(item) }
        }

        CarouselDestination.CardStack -> CardStackCarousel(items = items) { item ->
            CarouselCard(item = item, modifier = Modifier.fillMaxSize()) { DemoImage(item) }
        }

        CarouselDestination.Loop -> LoopCarousel(items = items, autoPlay = true) { item ->
            CarouselCard(item = item, modifier = Modifier.fillMaxSize()) { DemoImage(item) }
        }

        CarouselDestination.FullScreen -> Unit // handled separately
    }
}

@Composable
private fun FullScreenContent(onBack: () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        FullScreenCarousel(items = SampleData.items) { item ->
            CarouselCard(
                item = item,
                modifier = Modifier.fillMaxSize(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(0.dp),
            ) { DemoImage(item) }
        }

        FilledTonalIconButton(
            onClick = onBack,
            modifier = Modifier
                .systemBarsPadding()
                .padding(12.dp)
                .align(Alignment.TopStart),
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }
    }
}
