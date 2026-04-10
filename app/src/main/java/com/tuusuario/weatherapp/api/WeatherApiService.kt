package com.tuusuario.weatherapp.api

import com.tuusuario.weatherapp.model.WeatherResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz Retrofit que define los endpoints de la API de OpenWeatherMap.
 * Función 1: define cómo realizar la solicitud HTTP a la API.
 */
interface WeatherApiService {

    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q")      cityName: String,
        @Query("appid")  apiKey: String,
        @Query("units")  units: String = "metric",
        @Query("lang")   lang: String  = "es"
    ): Response<WeatherResponse>
}
