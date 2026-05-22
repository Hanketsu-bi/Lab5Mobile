package com.yourlastname.lab5mobile.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourlastname.lab5mobile.data.repository.FlightRepository
import com.yourlastname.lab5mobile.domain.model.Airport
import com.yourlastname.lab5mobile.domain.model.FavoriteFlight
import com.yourlastname.lab5mobile.domain.model.Flight
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch

class FlightSearchViewModel(
    private val repository: FlightRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    val airportSuggestions = _searchQuery.flatMapLatest { query ->
        if (query.isBlank()) {
            kotlinx.coroutines.flow.flowOf(emptyList())
        } else {
            repository.searchAirports(query)
        }
    }

    private val _selectedAirportCode = MutableStateFlow("")

    val flights = _selectedAirportCode.flatMapLatest { code ->
        if (code.isBlank()) {
            kotlinx.coroutines.flow.flowOf(emptyList())
        } else {
            repository.getFlightsFromAirport(code)
        }
    }

    val favoriteFlights = repository.getFavorites()

    init {
        viewModelScope.launch {
            repository.savedSearchQuery.collect { savedQuery ->
                if (savedQuery.isNotBlank()) {
                    _searchQuery.value = savedQuery
                    _selectedAirportCode.value = savedQuery
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query

        if (query.isBlank()) {
            _selectedAirportCode.value = ""
        }
    }

    fun onAirportSelected(airport: Airport) {
        _searchQuery.value = airport.iataCode
        _selectedAirportCode.value = airport.iataCode

        viewModelScope.launch {
            repository.saveSearchQuery(airport.iataCode)
        }
    }

    fun toggleFavorite(flight: Flight) {
        viewModelScope.launch {
            if (flight.isFavorite) {
                repository.removeFavorite(
                    flight.departureCode,
                    flight.destinationCode
                )
            } else {
                repository.addFavorite(
                    flight.departureCode,
                    flight.destinationCode
                )
            }
        }
    }

    fun removeFavorite(favoriteFlight: FavoriteFlight) {
        viewModelScope.launch {
            repository.removeFavorite(
                favoriteFlight.departureCode,
                favoriteFlight.destinationCode
            )
        }
    }
}