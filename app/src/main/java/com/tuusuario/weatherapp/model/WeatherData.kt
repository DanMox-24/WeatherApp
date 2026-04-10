package com.tuusuario.weatherapp.model

import com.google.gson.annotations.SerializedName

/**
 * Data class principal que representa los datos del clima procesados.
 * Se usa en toda la app para transportar la información.
 */
data class WeatherData(
    val cityName: String,
    val temperature: Double,
    val description: String,
    val humidity: Int,
    val icon: String,
    val feelsLike: Double = 0.0,
    val windSpeed: Double = 0.0
)

// ---- Clases para parsear la respuesta JSON de OpenWeatherMap ----

data class WeatherResponse(
    @SerializedName("name")    val name: String,
    @SerializedName("main")    val main: Main,
    @SerializedName("weather") val weather: List<WeatherDescription>,
    @SerializedName("wind")    val wind: Wind,
    @SerializedName("cod")     val cod: Int
)

data class Main(
    @SerializedName("temp")       val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("humidity")   val humidity: Int
)

data class WeatherDescription(
    @SerializedName("description") val description: String,
    @SerializedName("icon")        val icon: String,
    @SerializedName("main")        val main: String
)

data class Wind(
    @SerializedName("speed") val speed: Double
)
