package com.example.myweatherapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myweatherapp.MainViewModel

@Composable
fun LocationScreen(
    viewModel: MainViewModel
) {

    var city by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "MY LOCATION",
            style = MaterialTheme.typography.labelLarge
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Button(
            onClick = {
                viewModel.refreshLocation()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(viewModel.myLocationName)
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Search City",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(
            value = city,
            onValueChange = {
                city = it
            },
            label = {
                Text("Canadian Only")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Button(
            onClick = {
                viewModel.addLocation(city)
                city = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Location")
        }

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        Text(
            text = "Saved Locations",
            style = MaterialTheme.typography.headlineSmall
        )

        viewModel.savedLocations.forEach { location ->

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Button(
                    onClick = {
                        viewModel.selectLocation(location)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(location)
                }

                IconButton(
                    onClick = {
                        viewModel.removeLocation(location)
                    }
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Delete"
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(8.dp)
            )
        }

    }
}