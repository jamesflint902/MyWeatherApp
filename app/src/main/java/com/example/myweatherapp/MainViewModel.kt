package com.example.myweatherapp

import android.annotation.SuppressLint
import android.app.Application
import android.location.Location
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myweatherapp.data.WeatherApi
import com.example.myweatherapp.data.dao.Weather
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.core.content.edit

class MainViewModel(app: Application) : AndroidViewModel(app) {

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(app)

    var location by mutableStateOf<Location?>(null) // NOTE: import Android's built-in Location class  android.location.Location
        private set

    var weather by mutableStateOf<Weather?>(null)
        private set

    var error by mutableStateOf<String?>(null)
        private set


    var myLocationName by mutableStateOf("")
        private set

    private val prefs =
        app.getSharedPreferences(
            "weather_prefs",
            Application.MODE_PRIVATE
        )

    var savedLocations by mutableStateOf(
        prefs.getStringSet(
            "saved_locations",
            emptySet()
        )?.toList() ?: emptyList()
    )
        private set

    @SuppressLint("MissingPermission") // silence warning
    fun refreshLocation() {
        fusedLocationClient
            .getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { result ->
                location = result
                //call function to get weather!! here
                location?.let {
                    getWeather("${it.latitude},${it.longitude}",isGpsLocation = true)
                }
                val latlng = "lat: ${location?.latitude}, lng: ${location?.longitude}"
                Log.i("MainViewModel", "Phone is location at $latlng.")
            }
    }


    private val api = Retrofit.Builder()
        .baseUrl("https://api.weatherapi.com/") // API hostname
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherApi::class.java) // Interface

    fun getWeather(query: String,isGpsLocation: Boolean = false) {
        // Launch co-routine
        viewModelScope.launch {
            //put inside a try catch to get errors
            // put
            try {
                weather = api.getWeather(BuildConfig.API_KEY, query)
                error = null
                if (isGpsLocation) {
                    myLocationName = weather?.location?.name ?: ""
                }
            } catch (e: Exception) {
                Log.e("MainViewModel", e.toString())
                error = "The Weather $query was not found"
            }
        }
    }

    fun addLocation(city: String) {

        if (
            city.isNotBlank() &&
            !savedLocations.contains(city)
        ) {

            savedLocations = savedLocations + city

            prefs.edit {
                putStringSet(
                    "saved_locations",
                    savedLocations.toSet()
                )
            }
        }
    }

    fun removeLocation(city: String) {

        savedLocations = savedLocations - city

        prefs.edit {
            putStringSet(
                "saved_locations",
                savedLocations.toSet()
            )
        }
    }

    fun selectLocation(city: String) {
        getWeather(city)
    }
}
