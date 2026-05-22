package com.yourlastname.lab5mobile.domain.model

data class Flight(
    val departureCode: String,
    val destinationCode: String,
    val destinationName: String,
    val isFavorite: Boolean
)