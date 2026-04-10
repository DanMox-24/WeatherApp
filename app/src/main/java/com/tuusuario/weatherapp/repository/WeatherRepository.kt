package com.tuusuario.weatherapp.repository

import com.tuusuario.weatherapp.api.RetrofitClient
import com.tuusuario.weatherapp.model.WeatherData
import com.tuusuario.weatherapp.model.WeatherResponse

/**
 * Repository: única fuente de datos para la app.
 * Se encarga de obtener datos de la API y devolverlos procesados.
 */
class WeatherRepository {

    private val apiService = RetrofitClient.weatherApiService

    /**
     * Función 1: Realiza la solicitud a la API.
     * Incluye ciclo while para reintento en caso de fallo temporal.
     */
    suspend fun fetchWeather(cityName: String): Result<WeatherData> {
        var attempts = 0

        // Ciclo while: reintenta hasta 2 veces si hay error de red
        while (attempts < 2) {
            try {
                val response = apiService.getCurrentWeather(
                    cityName = cityName,
                    apiKey   = RetrofitClient.API_KEY
                )

                return if (response.isSuccessful && response.body() != null) {
                    // Función 2: procesar los datos recibidos
                    val weatherData = parseWeatherResponse(response.body()!!)
                    Result.success(weatherData)
                } else {
                    // Código 404 = ciudad no encontrada
                    Result.failure(
                        Exception("No se encontró la ciudad \"$cityName\". Verifica el nombre e intenta de nuevo.")
                    )
                }
            } catch (e: java.net.UnknownHostException) {
                return Result.failure(Exception("Sin conexión a internet. Verifica tu red."))
            } catch (e: java.net.SocketTimeoutException) {
                attempts++
                if (attempts >= 2) {
                    return Result.failure(Exception("La conexión tardó demasiado. Intenta de nuevo."))
                }
                // Espera breve antes del reintento
                kotlinx.coroutines.delay(1000)
            } catch (e: Exception) {
                return Result.failure(Exception("Error inesperado: ${e.message}"))
            }
        }
        return Result.failure(Exception("No se pudo obtener el clima. Intenta más tarde."))
    }

    /**
     * Función 2: Procesa los datos JSON recibidos y los convierte en un objeto WeatherData.
     */
    private fun parseWeatherResponse(response: WeatherResponse): WeatherData {
        return WeatherData(
            cityName    = response.name,
            temperature = response.main.temp,
            description = response.weather.firstOrNull()?.description ?: "Sin descripción",
            humidity    = response.main.humidity,
            icon        = response.weather.firstOrNull()?.icon ?: "01d",
            feelsLike   = response.main.feelsLike,
            windSpeed   = response.wind.speed
        )
    }
}
