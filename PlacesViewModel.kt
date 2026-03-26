package com.example.task4.ui

import androidx.lifecycle.ViewModel
import com.example.task4.data.Place
import com.example.task4.data.PlacesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlacesViewModel : ViewModel() {
    private val _places = MutableStateFlow<List<Place>>(emptyList())
    val places: StateFlow<List<Place>> = _places.asStateFlow()

    private val _selectedPlace = MutableStateFlow<Place?>(null)
    val selectedPlace: StateFlow<Place?> = _selectedPlace.asStateFlow()

    fun loadPlaces(category: String) {
        _places.value = PlacesRepository.getPlacesByCategory(category)
    }

    fun selectPlace(placeId: Int) {
        _selectedPlace.value = PlacesRepository.getPlaceById(placeId)
    }
}
