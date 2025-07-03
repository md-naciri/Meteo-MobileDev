package com.example.meteo.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.material.ScalingLazyColumn
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.VignettePosition
import androidx.wear.compose.material.items
import com.example.meteo.presentation.components.SearchSection
import com.example.meteo.presentation.components.WeatherItemCard
import com.example.meteo.presentation.viewmodel.WeatherViewModel

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    val configuration = LocalConfiguration.current
    val isWearDevice = configuration.screenWidthDp < 300
    
    if (isWearDevice) {
        WearWeatherUI(viewModel)
    } else {
        PhoneWeatherUI(viewModel)
    }
}

@Composable
private fun PhoneWeatherUI(viewModel: WeatherViewModel) {
    var searchText by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        SearchSection(
            searchText = searchText,
            onSearchTextChange = { searchText = it },
            onSearchClick = { 
                viewModel.fetchWeatherData(searchText)
            }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.weatherItems.toList()) { item ->
                WeatherItemCard(item = item)
            }
        }
    }
}

@Composable
private fun WearWeatherUI(viewModel: WeatherViewModel) {
    var searchText by remember { mutableStateOf("") }
    
    Scaffold(
        timeText = { TimeText() },
        vignette = { Vignette(VignettePosition.TopAndBottom) }
    ) {
        ScalingLazyColumn(
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            item {
                SearchSection(
                    searchText = searchText,
                    onSearchTextChange = { searchText = it },
                    onSearchClick = { 
                        viewModel.fetchWeatherData(searchText)
                    },
                    isCompact = true
                )
            }
            
            items(viewModel.weatherItems) { item ->
                WeatherItemCard(
                    item = item,
                    isCompact = true
                )
            }
        }
    }
}