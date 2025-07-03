package com.example.meteo.data.repository

import com.example.meteo.data.model.WeatherItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class WeatherRepository {
    
    private val apiKey = "3aed5994bdf03d38f905f7778ecd3842"
    private val baseUrl = "https://api.openweathermap.org/data/2.5/forecast"
    
    suspend fun getWeatherData(city: String): List<WeatherItem> = withContext(Dispatchers.IO) {
        try {
            val urlString = "$baseUrl?q=$city&appid=$apiKey&units=metric"
            val url = URL(urlString)
            val connection = url.openConnection() as HttpURLConnection
            
            connection.apply {
                requestMethod = "GET"
                connectTimeout = 5000
                readTimeout = 5000
            }
            
            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                val response = connection.inputStream.bufferedReader().use { it.readText() }
                parseWeatherResponse(response)
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    private fun parseWeatherResponse(response: String): List<WeatherItem> {
        return try {
            val jsonObject = JSONObject(response)
            val list = jsonObject.getJSONArray("list")
            val weatherItems = mutableListOf<WeatherItem>()
            
            val maxItems = minOf(8, list.length())
            for (i in 0 until maxItems) {
                val item = list.getJSONObject(i)
                val main = item.getJSONObject("main")
                val weather = item.getJSONArray("weather").getJSONObject(0)
                
                weatherItems.add(
                    WeatherItem(
                        date = item.getString("dt_txt"),
                        minTemp = main.getDouble("temp_min").toInt(),
                        maxTemp = main.getDouble("temp_max").toInt(),
                        pressure = main.getInt("pressure"),
                        humidity = main.getInt("humidity"),
                        iconCode = weather.getString("icon"),
                        description = weather.getString("description")
                    )
                )
            }
            weatherItems
        } catch (e: Exception) {
            emptyList()
        }
    }
}