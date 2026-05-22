package com.yourlastname.lab5mobile.data.repository

import com.yourlastname.lab5mobile.domain.model.Airport
import com.yourlastname.lab5mobile.domain.model.FavoriteFlight
import com.yourlastname.lab5mobile.domain.model.Flight
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FlightRepository {

    private val airports = listOf(
        Airport(1, "SFO", "San Francisco International Airport", 100000),
        Airport(2, "LAX", "Los Angeles International Airport", 120000),
        Airport(3, "JFK", "John F. Kennedy International Airport", 110000),
        Airport(4, "ORD", "Chicago O'Hare International Airport", 90000),
        Airport(5, "DFW", "Dallas/Fort Worth International Airport", 85000),
        Airport(6, "DEN", "Denver International Airport", 80000),
        Airport(7, "MIA", "Miami International Airport", 75000),
        Airport(8, "SEA", "Seattle Tacoma International Airport", 70000)
    )

    private val favorites = MutableStateFlow<List<FavoriteFlight>>(emptyList())
    private val savedQuery = MutableStateFlow("")

    val savedSearchQuery: Flow<String> = savedQuery

    fun searchAirports(query: String): Flow<List<Airport>> {
        return MutableStateFlow(
            airports.filter {
                it.iataCode.contains(query, ignoreCase = true) ||
                        it.name.contains(query, ignoreCase = true)
            }
        )
    }

    fun getFlightsFromAirport(departureCode: String): Flow<List<Flight>> {
        return favorites.map { favoriteList ->
            airports
                .filter { it.iataCode != departureCode }
                .map { airport ->
                    Flight(
                        departureCode = departureCode,
                        destinationCode = airport.iataCode,
                        destinationName = airport.name,
                        isFavorite = favoriteList.any {
                            it.departureCode == departureCode &&
                                    it.destinationCode == airport.iataCode
                        }
                    )
                }
        }
    }

    fun getFavorites(): Flow<List<FavoriteFlight>> = favorites

    suspend fun saveSearchQuery(query: String) {
        savedQuery.value = query
    }

    suspend fun addFavorite(departureCode: String, destinationCode: String) {
        val current = favorites.value.toMutableList()
        val favorite = FavoriteFlight(departureCode, destinationCode)

        if (!current.contains(favorite)) {
            current.add(favorite)
            favorites.value = current
        }
    }

    suspend fun removeFavorite(departureCode: String, destinationCode: String) {
        favorites.value = favorites.value.filterNot {
            it.departureCode == departureCode &&
                    it.destinationCode == destinationCode
        }
    }
}