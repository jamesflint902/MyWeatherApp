package com.example.myweatherapp.data.dao


import com.google.gson.annotations.SerializedName

data class Weather(
    val location: Location,
    val current: Current,
    val forecast: Forecast
)

data class Location(
    val name: String
)

data class Current(
    @SerializedName("temp_c")
    val tempCelsius: Double,

    @SerializedName("feelslike_c")
    val feelsLikeCelsius: Double,

    @SerializedName("wind_kph")
    val windKph: Double,

    @SerializedName("wind_dir")
    val windDirection: String,

    val humidity: Int,

    @SerializedName("condition")
    val condition: Condition,

    @SerializedName("precip_mm")
    val precipMm: Double
)

data class Condition(
    val text: String,
    val icon: String
)

data class Forecast(
    @SerializedName("forecastday")
    val forecastDays: List<ForecastDay>
)

data class ForecastDay(
    val date: String,
    val day: Day
)

data class Day(
    @SerializedName("maxtemp_c")
    val maxTempCelsius: Double,

    @SerializedName("mintemp_c")
    val minTempCelsius: Double,

    @SerializedName("maxwind_kph")
    val maxWindKph: Double,

    @SerializedName("daily_chance_of_rain")
    val chanceOfRain: Int,

    @SerializedName("totalprecip_mm")
    val precipitationMm: Double,

    @SerializedName("avghumidity")
    val humidity: Double,

    val condition: Condition
)
//need to do condition next!