package com.example.myweatherapp.data.dao

data class Weather(
    val location: Location,
    val current: Current
)

data class Location(
    val name: String
)

data class Current(
    val temp_c: Double,
    val humidity: Int
)

//data class