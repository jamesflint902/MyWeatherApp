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


import com.example.myweatherapp.ui.Navigation

import com.example.myweatherapp.ui.theme.MyWeatherAppTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            var darkMode by remember {
                mutableStateOf(false)
            }

            MyWeatherAppTheme(
                darkTheme = darkMode
            ) {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    Navigation(
                        darkMode = darkMode,
                        onToggleTheme = {
                            darkMode = !darkMode
                        }
                    )
                }
            }
        }
    }
}

//To-Do!!!
//Map weather conditions to your drawable icons or use Api images
//Add a loading state (CircularProgressIndicator).
//Add an error message when the API request fails.
//Move the API key into local.properties so it isn't hardcoded.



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