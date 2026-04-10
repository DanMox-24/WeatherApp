package com.tuusuario.weatherapp.model

/**
 * Clase base abstracta que representa el clima general.
 * CurrentWeather y ForecastWeather heredan de esta clase.
 */
abstract class Weather(
    val cityName: String,
    val temperature: Double,
    val humidity: Int,
    val icon: String
) {
    // Método polimórfico: cada subclase lo implementa de manera diferente
    abstract fun getWeatherSummary(): String

    // Métodos comunes disponibles para todas las subclases
    fun getTemperatureCelsius(): String = "%.1f°C".format(temperature)

    fun getHumidityText(): String = "Humedad: $humidity%"
}
