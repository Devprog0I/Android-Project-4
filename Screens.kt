package com.example.task4.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.task4.data.Place
import com.example.task4.data.PlacesRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(navController: NavController, windowSizeClass: WindowSizeClass) {
    val categories = PlacesRepository.getCategories()
    Scaffold(
        topBar = { 
            TopAppBar(title = { Text("Категории") }) 
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(categories) { category ->
                Card(
                    onClick = { navController.navigate("places/$category") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Text(category, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlacesScreen(
    category: String, 
    navController: NavController, 
    windowSizeClass: WindowSizeClass
) {
    val viewModel: PlacesViewModel = viewModel()
    val places by viewModel.places.collectAsState()
    val selectedPlace by viewModel.selectedPlace.collectAsState()

    LaunchedEffect(category) {
        viewModel.loadPlaces(category)
    }

    val isExpanded = windowSizeClass.widthSizeClass == WindowWidthSizeClass.Expanded

    Scaffold(
        topBar = { 
            TopAppBar(
                title = { Text(category) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            ) 
        }
    ) { padding ->
        if (isExpanded) {
            Row(modifier = Modifier.fillMaxSize().padding(padding)) {
                Box(modifier = Modifier.weight(1f)) {
                    PlacesList(places = places, onPlaceClick = { viewModel.selectPlace(it.id) })
                }
                Box(modifier = Modifier.weight(1.5f)) {
                    if (selectedPlace != null) {
                        PlaceDetails(place = selectedPlace!!)
                    } else {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Выберите место из списка", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
        } else {
            PlacesList(
                places = places, 
                onPlaceClick = { navController.navigate("details/${it.id}") },
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
fun PlacesList(
    places: List<Place>, 
    onPlaceClick: (Place) -> Unit, 
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(places) { place ->
            PlaceItem(place, onItemClick = { onPlaceClick(place) })
        }
    }
}

@Composable
fun PlaceItem(place: Place, onItemClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = onItemClick
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            // Фото из интернета
            AsyncImage(
                model = place.imageUrl,
                contentDescription = place.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(place.color),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = place.name, style = MaterialTheme.typography.titleLarge)
                Text(text = "Рейтинг: ${place.rating}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun PlaceDetails(place: Place, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        // Большое фото из интернета
        AsyncImage(
            model = place.imageUrl,
            contentDescription = place.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(MaterialTheme.shapes.large)
                .background(place.color),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = place.name, style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Категория: ${place.category}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = place.description, style = MaterialTheme.typography.bodyLarge)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    placeId: Int, 
    navController: NavController, 
    windowSizeClass: WindowSizeClass
) {
    val viewModel: PlacesViewModel = viewModel()
    val place by viewModel.selectedPlace.collectAsState()

    LaunchedEffect(placeId) {
        viewModel.selectPlace(placeId)
    }

    Scaffold(
        topBar = { 
            TopAppBar(
                title = { Text("Детали") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            ) 
        }
    ) { padding ->
        place?.let {
            PlaceDetails(place = it, modifier = Modifier.padding(padding))
        }
    }
}
