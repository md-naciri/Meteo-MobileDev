package com.example.meteo.data.model

data class WeatherItem(
    val date: String,
    val minTemp: Int,
    val maxTemp: Int,
    val pressure: Int,
    val humidity: Int,
    val iconCode: String,
    val description: String = ""
)