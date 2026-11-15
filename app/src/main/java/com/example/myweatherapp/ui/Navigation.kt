package com.example.myweatherapp.ui


import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myweatherapp.MainViewModel
import com.example.myweatherapp.R
import com.example.myweatherapp.ui.screens.DailyWeatherScreen
import com.example.myweatherapp.ui.screens.LocationScreen
import com.example.myweatherapp.ui.screens.NowWeatherScreen


// 1. Framework imports for NavHost and the graph builder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Navigation(
    darkMode: Boolean,
    onToggleTheme: () -> Unit
) {

    val navController = rememberNavController()
    var selectedIndex by remember {
        mutableIntStateOf(0)
    }

    val viewModel: MainViewModel = viewModel()


    // Begin: Ask permission to get device location.
    // Note: If permission is previously granted, the dialog won't appear and refreshLocation() will get called.
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results.values.any { it }) {
            viewModel.refreshLocation() // call a function to get the current location for device
        }
    }

    LaunchedEffect(Unit) {
        launcher.launch(
            arrayOf(
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        )
    }
    // End: Ask permission to get device location.

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = Color(0xFF1B263B),
                    titleContentColor = Color(0xFFE0E5EB),
                ),

                title = {
                    Text(
                        text = viewModel.weather?.location?.name ?: "Loading...",
                        color = Color(0xFFE0E5EB)
                    )
                },

                //viewModel.weather.location.name



                actions = {

                    IconButton(
                        onClick = {
                            navController.navigate("locations")
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_action_name),
                            contentDescription = "Locations",
                            tint = Color(0xFFE0E5EB)
                        )
                    }

                    IconButton(
                        onClick = onToggleTheme
                    ) {
                        Icon(
                            painter = painterResource(
                                id = if (darkMode)
                                    R.drawable.lightcloudy
                                else
                                    R.drawable.darkcloud
                            ),
                            contentDescription = "Toggle Theme",
                            tint = Color(0xFFE0E5EB)
                        )
                    }
                }
            )
        },

//BOTTOM BAR
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF1B263B),
                windowInsets = NavigationBarDefaults.windowInsets
            )
            {
                // NavigationBarItem()
                //search - 0
                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.today),
                            contentDescription = "Today"
                        )
                    },
                    label = {
                        Text(
                            "Now",
                            color = Color(0xFFE0E5EB)
                        )
                    },
                    selected = selectedIndex == 0,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFE0E5EB),
                        unselectedIconColor = Color(0xFF8A9BA8),
                        selectedTextColor = Color(0xFFE0E5EB),
                        unselectedTextColor = Color(0xFF8A9BA8),
                        indicatorColor = Color(0xFF2E3A4F)
                    ),

                    onClick = {
                        selectedIndex = 0
                        navController.navigate("now") {
//                            popUpTo(navController.graph.findStartDestination().id) {
//                                saveState = true
//                            }
//                            launchSingleTop = true
//                            restoreState = true
//                        }
                        }
                    }
                )
                //3day forecast
                NavigationBarItem(

                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.threeday),
                            contentDescription = "icon!"
                        )
                    },
                    label = {
                        Text(
                            "3Day",
                            color = Color(0xFFE0E5EB)
                        )
                    },

                    selected = selectedIndex == 1,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFE0E5EB),
                        unselectedIconColor = Color(0xFF8A9BA8),
                        selectedTextColor = Color(0xFFE0E5EB),
                        unselectedTextColor = Color(0xFF8A9BA8),
                        indicatorColor = Color(0xFF2E3A4F)
                    ),

                    onClick = {
                        selectedIndex = 1
                        navController.navigate("daily") {
//                            popUpTo(navController.graph.findStartDestination().id) {
//                                saveState = true
//                            }
//                            launchSingleTop = true
//                            restoreState = true
                        }
                    }
                )
            }
        }



    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "now",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = "now") {
                NowWeatherScreen(viewModel)
            }
            composable(route = "daily") {
                DailyWeatherScreen(viewModel)
            }
            composable("locations") {
                LocationScreen(viewModel)
            }
        }
    }
}