package com.example.myweatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myweatherapp.models.WeatherDaily
import java.text.SimpleDateFormat
import java.util.Locale
@Composable
fun DailyWeatherScreen(innerPadding: PaddingValues, dailyForecast: List<WeatherDaily>) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(innerPadding)
            .padding(20.dp)
    ) {

        Text(
            text = "${dailyForecast.firstOrNull()?.location ?: ""} ",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {

            items(dailyForecast) { day ->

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

                            val formattedDate = SimpleDateFormat("EEE, MMM d", Locale.CANADA)
                                .format(day.date)

                            Text(
                                text = formattedDate,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = day.forecast,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(Modifier.height(16.dp))

                            Text(
                                text = "High: ${day.tempHigh}°C   Low: ${day.tempLow}°C",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )

                            Text(
                                text = "Rain: ${day.rainChance}% (${day.rainAmount} mm)",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )

                            Text(
                                text = "Humidity: ${day.humidity}%",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )

                            Text(
                                text = "Wind: ${day.maxWindSpeed} kph",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 16.sp
                            )
                        }

                        Image(
                            painter = painterResource(id = day.resourceId),
                            contentDescription = day.forecast,
                            modifier = Modifier
                                .size(96.dp)
                                .padding(start = 16.dp)
                        )
                    }
                }
            }
        }
    }
}