package com.example.myweatherapp.models

data class WeatherNow(

    val temperature: Int,

    val resourceId: Int, // drawable/image

    val forecast: String,

    val speed: Int,

    val direction: String,

    val location: String,

    val feelsLike: Int,

    val humidity: Int,

    val rainChance: Int,

    val rainAmount: Int

)