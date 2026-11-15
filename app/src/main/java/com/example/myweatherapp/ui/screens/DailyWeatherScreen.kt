package com.example.myweatherapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.myweatherapp.MainViewModel
import java.text.SimpleDateFormat
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.unit.sp

@Composable
fun DailyWeatherScreen(
    viewModel: MainViewModel
) {

    val weather = viewModel.weather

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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {

//        Text(
//            text = weather.location.name,
//            color = MaterialTheme.colorScheme.onBackground,
//            fontSize = 24.sp,
//            fontWeight = FontWeight.Medium
//        )
//
//        Spacer(Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {

            items(
                weather?.forecast?.forecastDays ?: emptyList()
            ) { day ->

                val inputFormat = SimpleDateFormat(
                    "yyyy-MM-dd",
                    LocalLocale.current.platformLocale
                )

                val outputFormat = SimpleDateFormat(
                    "EEE, MMM d",
                    LocalLocale.current.platformLocale
                )

                val formattedDate =
                    outputFormat.format(inputFormat.parse(day.date)!!)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .padding(24.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = formattedDate,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = day.day.condition.text,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(Modifier.height(16.dp))

                            Text(
                                text = "High: ${day.day.maxTempCelsius.toInt()}°C   Low: ${day.day.minTempCelsius.toInt()}°C",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )

                            Text(
                                text = "Rain: ${day.day.chanceOfRain}% (${day.day.precipitationMm} mm)",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )

                            Text(
                                text = "Humidity: ${day.day.humidity.toInt()}%",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )

                            Text(
                                text = "Wind: ${day.day.maxWindKph.toInt()} kph",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )
                        }

                        AsyncImage(
                            model = "https:${day.day.condition.icon}"
                                .replace("64x64", "128x128"),
                            contentDescription = day.day.condition.text,
                            modifier = Modifier
                                .size(100.dp)
                                .padding(start = 16.dp)
                        )
                    }
                }
            }
        }
    }
}
//@Composable
//fun DailyWeatherScreen(innerPadding: PaddingValues, dailyForecast: List<WeatherDaily>) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(MaterialTheme.colorScheme.background)
////            .padding(innerPadding)
//            .padding(20.dp)
//    ) {
//
//        Text(
//            text = "Halifax, Nova Scotia",
//            color = MaterialTheme.colorScheme.onBackground,
//            fontSize = 24.sp,
//            fontWeight = FontWeight.Medium
//        )
//
//        Spacer(Modifier.height(24.dp))
//
//        LazyColumn(
//            modifier = Modifier.fillMaxWidth()
//        ) {
//
//            items(dailyForecast) { day ->
//
//                Card(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(vertical = 12.dp),
//                    colors = CardDefaults.cardColors(
//                        containerColor = MaterialTheme.colorScheme.surface
//                    ),
//                    shape = RoundedCornerShape(20.dp)
//                ) {
//
//                    Row(
//                        modifier = Modifier
//                            .padding(24.dp)
//                            .fillMaxWidth(),
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//
//                        Column(
//                            modifier = Modifier.weight(1f)
//                        ) {
//
//                            Text(
//                                text = day.date,
//                                color = MaterialTheme.colorScheme.onSurface,
//                                fontSize = 18.sp,
//                                fontWeight = FontWeight.Medium
//                            )
//
//
//                            Spacer(Modifier.height(12.dp))
//
//                            Text(
//                                text = day.forecast,
//                                color = MaterialTheme.colorScheme.onSurface,
//                                fontSize = 20.sp,
//                                fontWeight = FontWeight.Medium
//                            )
//
//                            Spacer(Modifier.height(16.dp))
//
//                            Text(
//                                text = "High: ${day.tempHigh}°C   Low: ${day.tempLow}°C",
//                                color = MaterialTheme.colorScheme.onSurface,
//                                fontSize = 16.sp
//                            )
//
//                            Text(
//                                text = "Rain: ${day.rainChance}% (${day.rainAmount} mm)",
//                                color = MaterialTheme.colorScheme.onSurface,
//                                fontSize = 16.sp
//                            )
//
//                            Text(
//                                text = "Humidity: ${day.humidity}%",
//                                color = MaterialTheme.colorScheme.onSurface,
//                                fontSize = 16.sp
//                            )
//
//                            Text(
//                                text = "Wind: ${day.maxWindSpeed} kph",
//                                color = MaterialTheme.colorScheme.onSurface,
//                                fontSize = 16.sp
//                            )
//                        }
//
//                        Image(
//                            painter = painterResource(id = day.resourceId),
//                            contentDescription = day.forecast,
//                            modifier = Modifier
//                                .size(96.dp)
//                                .padding(start = 16.dp)
//                        )
//                    }
//                }
//            }
//        }
//    }
//}