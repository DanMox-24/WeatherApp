package com.tuusuario.weatherapp.model

/**
 * Clase hija que hereda de Weather.
 * Representa un pronóstico extendido del clima.
 */
class ForecastWeather(
    cityName: String,
    temperature: Double,
    humidity: Int,
    icon: String,
    val description: String,
    val maxTemp: Double,
    val minTemp: Double,
    val forecastDate: String
) : Weather(cityName, temperature, humidity, icon) {

    // Polimorfismo: implementación diferente para pronóstico extendido
    override fun getWeatherSummary(): String {
        return "Pronóstico $forecastDate en $cityName: " +
               "Máx %.1f°C / Mín %.1f°C — ${description.replaceFirstChar { it.uppercase() }}".format(maxTemp, minTemp)
    }
}
