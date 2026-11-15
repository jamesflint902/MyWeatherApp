package com.example.myweatherapp.models


data class WeatherDaily (

        val date: String,

        //val location: String,

        val forecast: String,

        val rainChance: Int,

        val rainAmount: Int,

        val humidity: Int,

        val tempHigh: Int,

        val tempLow: Int,

        val maxWindSpeed: Int,

        val resourceId: Int, // drawable/image

    )
