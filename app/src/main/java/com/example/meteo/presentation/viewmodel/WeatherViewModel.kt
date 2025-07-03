package com.example.meteo.presentation.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.meteo.data.model.WeatherItem
import com.example.meteo.data.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    
    private val repository = WeatherRepository()
    private val _weatherItems = mutableStateListOf<WeatherItem>()
    val weatherItems: SnapshotStateList<WeatherItem> get() = _weatherItems
    
    init {
        fetchWeatherData("Fes")
    }
    
    fun fetchWeatherData(city: String) {
        if (city.isBlank()) return
        
        viewModelScope.launch {
            val newItems = repository.getWeatherData(city.trim())
            _weatherItems.clear()
            _weatherItems.addAll(newItems)
        }
    }
}