package com.example.myweatherapp.models

import java.util.Date

data class WeatherDaily (

        val date: Date,

        val location: String,

        val forecast: String,

        val rainChance: Int,

        val rainAmount: Int,

        val humidity: Int,

        val tempHigh: Int,

        val tempLow: Int,

        val maxWindSpeed: Int,

        val resourceId: Int, // drawable/image

    )
