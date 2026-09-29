package com.example.myweatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myweatherapp.models.WeatherNow

@Composable
fun NowWeatherScreen(innerPadding: PaddingValues, weather: WeatherNow) {
    Column(modifier = Modifier.padding(innerPadding)) {

        Image(
            painter = painterResource(id = weather.resourceId),
            contentDescription = weather.forecast,
            modifier = Modifier.size(120.dp)
        )

        Text(weather.location)
        Text(weather.forecast)
        Text("${weather.temperature}°C")
        Text("Feels like ${weather.feelsLike}°C")
        Text("Wind: ${weather.direction} ${weather.speed} kph")
    }
}