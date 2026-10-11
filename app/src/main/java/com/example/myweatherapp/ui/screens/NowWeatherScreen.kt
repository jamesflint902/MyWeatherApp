package com.example.myweatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myweatherapp.models.WeatherNow

@Composable
fun NowWeatherScreen(innerPadding: PaddingValues, weather: WeatherNow) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1B2A))
            .padding(innerPadding)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Its Kinnd of Cold Out",
            color = Color(0xFFE0E5EB),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1B263B)
            ),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = weather.resourceId),
                    contentDescription = weather.forecast,
                    modifier = Modifier.size(180.dp)
                )

                Spacer(Modifier.height(16.dp))

                Text(weather.location,
                    color = Color(0xFFE0E5EB), fontSize = 18.sp)
                Text(weather.forecast,
                    color = Color(0xFFE0E5EB), fontSize = 22.sp)

                Spacer(Modifier.height(12.dp))

                Text(
                    "${weather.temperature}°C",
                    color = Color(0xFF415A77),
                    fontSize = 52.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Feels like ${weather.feelsLike}°C",
                    color = Color(0xFFE0E5EB),
                    fontSize = 16.sp
                )

                Spacer(Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Wind", color = Color(0xFFE0E5EB))
                    Text("${weather.direction} ${weather.speed} kph", color = Color(0xFFE0E5EB))
                }
            }
        }
    }
}
