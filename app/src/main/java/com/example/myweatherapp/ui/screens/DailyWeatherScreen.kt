package com.example.myweatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card // look into
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myweatherapp.models.WeatherDaily
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun DailyWeatherScreen(innerPadding: PaddingValues, dailyForecast: List<WeatherDaily>)
 {


    LazyColumn(
        modifier = Modifier
            .padding(16.dp)
    ) {

        items(dailyForecast) { day ->

            // card container for each day
            Card(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {

                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    //left sid e text
                    Column(
                        modifier = Modifier
                            .weight(1f)
                    ) {

                        // location
                        Text(
                            text = day.location,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier
                                .padding(bottom = 6.dp)
                        )

                        //date and formated
                        val formattedDate = SimpleDateFormat("EEE, MMM d", Locale.CANADA)
                            .format(day.date)

                        Text(
                            text = formattedDate,
                            style = MaterialTheme.typography.titleMedium
                        )

                        //forecast
                        Text(
                            text = day.forecast,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .padding(bottom = 12.dp)
                        )

                        // details
                        Text("High: ${day.tempHigh}°C   Low: ${day.tempLow}°C")
                        Text("Rain: ${day.rainChance}% (${day.rainAmount} mm)")
                        Text("Humidity: ${day.humidity}%")
                        Text("Wind: ${day.maxWindSpeed} kph")
                    }

                    // image on right side
                    Image(
                        painter = painterResource(id = day.resourceId),
                        contentDescription = day.forecast,
                        modifier = Modifier
                            .size(64.dp)
                            .padding(start = 12.dp)
                    )
                }
            }
        }
    }
}