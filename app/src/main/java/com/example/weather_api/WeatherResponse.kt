package com.example.weather_api

data class WeatherResponse(
    val main: Main,
    val weather: List<Weather>,
    val name: String         // city name returned by API
)

data class Main(
    val temp: Double,
    val humidity: Int
)

data class Weather(
    val description: String  // e.g. "clear sky"
)