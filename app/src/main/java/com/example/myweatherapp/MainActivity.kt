package com.example.myweatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myweatherapp.models.WeatherNow
import com.example.myweatherapp.ui.screens.NowWeatherScreen
import com.example.myweatherapp.ui.theme.MyWeatherAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyWeatherAppTheme {

                val weather = WeatherNow(
                    temperature = 6,
                    resourceId = R.drawable.cloudy,
                    forecast = "Overcast",
                    speed = 18,
                    direction = "SW",
                    location = "Halifax, Nova Scotia",
                    feelsLike = 2
                )

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NowWeatherScreen(innerPadding, weather)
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