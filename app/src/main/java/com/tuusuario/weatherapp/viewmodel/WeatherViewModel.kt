package com.tuusuario.weatherapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuusuario.weatherapp.model.WeatherData
import com.tuusuario.weatherapp.repository.WeatherRepository
import kotlinx.coroutines.launch

/**
 * Estados posibles de la interfaz de usuario.
 * Sealed class para manejar todos los casos de la UI.
 */
sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val data: WeatherData) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
    object Empty : WeatherUiState()
}

/**
 * ViewModel: intermediario entre la UI y el Repository.
 * La Activity solo observa el LiveData; no toca la lógica de datos.
 */
class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _uiState = MutableLiveData<WeatherUiState>(WeatherUiState.Empty)
    val uiState: LiveData<WeatherUiState> = _uiState

    // Lista de ciudades populares (se recorre con un ciclo for en la UI)
    val popularCities = listOf(
        "Bogotá", "Medellín", "Cali", "Cartagena",
        "Barranquilla", "Buenos Aires", "Lima", "Ciudad de México",
        "Madrid", "New York"
    )

    /**
     * Solicita el clima de una ciudad.
     * Valida la entrada antes de llamar al repository.
     */
    fun getWeather(cityName: String) {
        // Estructura condicional: validar que no esté vacío
        if (cityName.isBlank()) {
            _uiState.value = WeatherUiState.Error("Por favor ingresa el nombre de una ciudad.")
            return
        }

        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            val result = repository.fetchWeather(cityName.trim())
            result.fold(
                onSuccess = { data ->
                    _uiState.value = WeatherUiState.Success(data)
                },
                onFailure = { error ->
                    _uiState.value = WeatherUiState.Error(
                        error.message ?: "Error desconocido al obtener el clima."
                    )
                }
            )
        }
    }
}
