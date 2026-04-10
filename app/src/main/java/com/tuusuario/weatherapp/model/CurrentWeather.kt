package com.tuusuario.weatherapp.model

/**
 * Clase hija que hereda de Weather.
 * Representa el clima actual con propiedades específicas.
 */
class CurrentWeather(
    cityName: String,
    temperature: Double,
    humidity: Int,
    icon: String,
    val description: String,
    val feelsLike: Double,
    val windSpeed: Double
) : Weather(cityName, temperature, humidity, icon) {

    // Polimorfismo: implementación específica para clima actual
    override fun getWeatherSummary(): String {
        return "Ahora en $cityName: ${getTemperatureCelsius()}, " +
               "${description.replaceFirstChar { it.uppercase() }}. " +
               "Sensación térmica: %.1f°C | Viento: %.1f m/s".format(feelsLike, windSpeed)
    }

    fun getWindText(): String = "Viento: %.1f m/s".format(windSpeed)
}
