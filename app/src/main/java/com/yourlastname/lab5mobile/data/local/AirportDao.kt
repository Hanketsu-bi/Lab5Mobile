package com.yourlastname.lab5mobile.data.local

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {

    @Query("""
        SELECT * FROM airport
        WHERE iata_code LIKE '%' || :query || '%'
        OR name LIKE '%' || :query || '%'
        ORDER BY passengers DESC
        LIMIT 10
    """)
    fun searchAirports(query: String): Flow<List<AirportEntity>>

    @Query("""
        SELECT id, iata_code AS iataCode, name
        FROM airport
        WHERE iata_code != :departureCode
        ORDER BY passengers DESC
    """)
    fun getFlightsFromAirport(departureCode: String): Flow<List<FlightWithAirport>>
}