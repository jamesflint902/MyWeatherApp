package com.example.myweatherapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myweatherapp.MainViewModel
import kotlin.math.roundToInt
import androidx.compose.material3.CircularProgressIndicator
import coil3.compose.AsyncImage


// use asyn image and import coil
@Composable
fun NowWeatherScreen(
    viewModel: MainViewModel
) {

    val weather = viewModel.weather

//    LaunchedEffect(Unit) {
//        viewModel.getWeather("Halifax, Canada")
//    }

    if (weather == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                CircularProgressIndicator()

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Text(
                    text = "Loading weather..."
                )
            }
        }

        return
    }

    weather?.let { weather ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

//            Text(
//                text = weather.location.name,
//                color = MaterialTheme.colorScheme.onBackground,
//                fontSize = 24.sp,
//                fontWeight = FontWeight.Medium
//            )

            Spacer(Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {

                    //put image here!!
                    AsyncImage(
                        model = "https:${weather.current.condition.icon}"
                        .replace("64x64", "128x128"),
                        contentDescription = weather.current.condition.text,
                        modifier = Modifier.size(180.dp)
                    )

                    Spacer(Modifier.height(20.dp))

                    Text(
                        text = weather.current.condition.text,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "${weather.current.tempCelsius.roundToInt()}°C",
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 56.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Feels like ${weather.current.feelsLikeCelsius.roundToInt()}°C",
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 16.sp
                    )

                    Spacer(Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Wind",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 16.sp
                        )

                        Text(
                            "${weather.current.windDirection} ${weather.current.windKph.roundToInt()} kph",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 16.sp
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Humidity",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 16.sp
                        )

                        Text(
                            "${weather.current.humidity}%",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 16.sp
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Precipitation",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 16.sp
                        )

                        Text(
                            "${weather.forecast.forecastDays[0].day.chanceOfRain}% chance • ${weather.current.precipMm} mm",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

//@Composable
//fun NowWeatherScreen(innerPadding: PaddingValues, weather: WeatherNow) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(MaterialTheme.colorScheme.background)
//            .padding(innerPadding)
//            .padding(20.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        Text(
//            text = "${weather.location} ",
//            color = MaterialTheme.colorScheme.onBackground,
//            fontSize = 24.sp,
//            fontWeight = FontWeight.Medium
//        )
//
//        Spacer(Modifier.height(24.dp))
//
//        Card(
//            modifier = Modifier.fillMaxWidth(),
//            colors = CardDefaults.cardColors(
//                containerColor = MaterialTheme.colorScheme.surface
//            ),
//            shape = RoundedCornerShape(20.dp)
//        ) {
//            Column(
//                modifier = Modifier.padding(24.dp),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//
//                Image(
//                    painter = painterResource(id = weather.resourceId),
//                    contentDescription = weather.forecast,
//                    modifier = Modifier.size(160.dp)
//                )
//
//                Spacer(Modifier.height(20.dp))
//
//                Text(
//                    text = weather.forecast,
//                    color = MaterialTheme.colorScheme.onSurface,
//                    fontSize = 20.sp,
//                    fontWeight = FontWeight.Medium
//                )
//
//                Spacer(Modifier.height(16.dp))
//
//                Text(
//                    text = "${weather.temperature}°C",
//                    color = MaterialTheme.colorScheme.primary,
//                    fontSize = 56.sp,
//                    fontWeight = FontWeight.Bold
//                )
//
//                Text(
//                    text = "Feels like ${weather.feelsLike}°C",
//                    color = MaterialTheme.colorScheme.onSurface,
//                    fontSize = 16.sp
//                )
//
//                Spacer(Modifier.height(24.dp))
//
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.SpaceBetween
//                ) {
//                    Text("Wind", color = MaterialTheme.colorScheme.onSurface, fontSize = 16.sp)
//                    Text(
//                        "${weather.direction} ${weather.speed} kph",
//                        color = MaterialTheme.colorScheme.onSurface,
//                        fontSize = 16.sp
//                    )
//                }
//            }
//        }
//    }
//}