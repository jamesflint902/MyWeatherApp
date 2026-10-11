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
import androidx.compose.material3.Card // look into
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
            .background(Color(0xFF0D1B2A))
            .padding(innerPadding)
            .padding(20.dp)
    ) {

        Text(
            text = "Upcoming Weather Report!",
            color = Color(0xFFE0E5EB),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {

            items(dailyForecast) { day ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1B263B)
                    ),
                    shape = RoundedCornerShape(24.dp)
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

                            Text(day.location,
                                color = Color(0xFFE0E5EB),
                                fontSize = 18.sp)

                            val formattedDate = SimpleDateFormat("EEE, MMM d", Locale.CANADA)
                                .format(day.date)

                            Text(formattedDate,
                                color = Color(0xFFE0E5EB),
                                fontSize = 16.sp)

                            Text(day.forecast,
                                color = Color(0xFFE0E5EB),
                                fontSize = 20.sp,
                                modifier = Modifier.padding(vertical = 12.dp))

                            Text("High: ${day.tempHigh}°C   Low: ${day.tempLow}°C",
                                color = Color(0xFFE0E5EB))

                            Text("Rain: ${day.rainChance}% (${day.rainAmount} mm)",
                                color = Color(0xFFE0E5EB))

                            Text("Humidity: ${day.humidity}%",
                                color = Color(0xFFE0E5EB))

                            Text("Wind: ${day.maxWindSpeed} kph",
                                color = Color(0xFFE0E5EB))
                        }

                        Image(
                            painter = painterResource(id = day.resourceId),
                            contentDescription = day.forecast,
                            modifier = Modifier
                                .size(96.dp)
                                .padding(start = 12.dp)
                        )
                    }
                }
            }
        }
    }
}