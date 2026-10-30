package com.example.myweatherapp

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myweatherapp.data.WeatherApi
import com.example.myweatherapp.data.dao.Weather
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {

    var weather by mutableStateOf<Weather?>(null)
        private set

    var error by mutableStateOf<String?>(null)
        private set


    private val api = Retrofit.Builder()
        .baseUrl("https://api.weatherapi.com/") // API hostname
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherApi::class.java) // Interface

    fun searchWeather(query: String) {
        // Launch co-routine
        viewModelScope.launch {
            //put inside a try catch to get errors
            // put
            try {
                weather = api.getWeather("", query)
                error = null;
            } catch (e: Exception) {
                Log.e("MainViewModel", e.toString())
                error = "The Weather $query was not found"
            }
        }
    }
}