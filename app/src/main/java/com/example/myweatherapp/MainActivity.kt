package com.example.myweatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue


import androidx.compose.ui.Modifier

import com.example.myweatherapp.models.WeatherDaily
import com.example.myweatherapp.models.WeatherNow
import com.example.myweatherapp.ui.Navigation

import com.example.myweatherapp.ui.theme.MyWeatherAppTheme
import java.util.Date

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            var darkMode by remember { mutableStateOf(false) }


            MyWeatherAppTheme(darkTheme = darkMode) {

                val weather = WeatherNow(
                    temperature = 6,
                    resourceId = R.drawable.lightrain,
                    forecast = "Raining",
                    speed = 18,
                    direction = "SW",
                    location = "Halifax, Nova Scotia",
                    feelsLike = 2
                )

                val dailyForecast = listOf(
                    WeatherDaily(
                        date = Date(),
                        location = "Halifax, Nova Scotia",
                        forecast = "Cloudy",
                        rainChance = 40,
                        rainAmount = 2,
                        humidity = 70,
                        tempHigh = 10,
                        tempLow = 4,
                        maxWindSpeed = 22,
                        resourceId = R.drawable.lightcloudy
                    ),
                    WeatherDaily(
                        date = Date(),
                        location = "Halifax, Nova Scotia",
                        forecast = "Thunderstorm",
                        rainChance = 80,
                        rainAmount = 12,
                        humidity = 90,
                        tempHigh = 8,
                        tempLow = 3,
                        maxWindSpeed = 35,
                        resourceId = R.drawable.lightthunder
                    ),
                    WeatherDaily(
                        date = Date(),
                        location = "Halifax, Nova Scotia",
                        forecast = "Sunny",
                        rainChance = 10,
                        rainAmount = 0,
                        humidity = 50,
                        tempHigh = 12,
                        tempLow = 5,
                        maxWindSpeed = 15,
                        resourceId = R.drawable.lightsun
                    )
                )

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    Navigation(
                        weatherNow = weather,
                        dailyForecast = dailyForecast,
                        darkMode = darkMode,
                        onToggleTheme = { darkMode = !darkMode }
                    )
                }
            }
        }
    }
}
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    MyWeatherAppTheme {
//        Greeting("Android")
//    }
//}