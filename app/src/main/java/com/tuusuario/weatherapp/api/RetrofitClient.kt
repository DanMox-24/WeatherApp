package com.tuusuario.weatherapp.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton que configura y provee el cliente Retrofit.
 */
object RetrofitClient {

    // =====================================================
    // ⚠️  REEMPLAZA ESTE VALOR CON TU API KEY
    //     Obtén una gratis en: https://openweathermap.org
    // =====================================================
    const val API_KEY = "5a6a1ede52d709ee38ff06159381b9da"

    private const val BASE_URL = "https://api.openweathermap.org/data/2.5/"

    val weatherApiService: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApiService::class.java)
    }
}
