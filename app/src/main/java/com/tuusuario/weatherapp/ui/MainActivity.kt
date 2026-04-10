package com.tuusuario.weatherapp.ui

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.tuusuario.weatherapp.databinding.ActivityMainBinding
import com.tuusuario.weatherapp.model.CurrentWeather
import com.tuusuario.weatherapp.model.WeatherData
import com.tuusuario.weatherapp.viewmodel.WeatherUiState
import com.tuusuario.weatherapp.viewmodel.WeatherViewModel

/**
 * Activity principal: solo maneja la UI.
 * Toda la lógica de datos pasa por WeatherViewModel.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()
    private lateinit var cityAdapter: CityAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCitiesList()
        setupListeners()
        observeViewModel()
    }

    /**
     * Configura el RecyclerView con ciudades populares.
     * Ciclo for: recorre la lista del ViewModel para construir el adapter.
     */
    private fun setupCitiesList() {
        val cities = mutableListOf<String>()

        // Ciclo for: recorre las ciudades populares del ViewModel
        for (city in viewModel.popularCities) {
            cities.add(city)
        }

        cityAdapter = CityAdapter(cities) { selectedCity ->
            binding.etCityName.setText(selectedCity)
            hideKeyboard()
            viewModel.getWeather(selectedCity)
        }

        binding.rvCities.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = cityAdapter
        }
    }

    private fun setupListeners() {
        binding.btnSearch.setOnClickListener {
            val cityName = binding.etCityName.text.toString()
            hideKeyboard()
            viewModel.getWeather(cityName)
        }

        // Buscar al presionar Enter en el teclado
        binding.etCityName.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                hideKeyboard()
                viewModel.getWeather(binding.etCityName.text.toString())
                true
            } else false
        }
    }

    private fun observeViewModel() {
        viewModel.uiState.observe(this) { state ->
            when (state) {
                is WeatherUiState.Loading -> showLoading()
                is WeatherUiState.Success -> showWeather(state.data)
                is WeatherUiState.Error   -> showError(state.message)
                is WeatherUiState.Empty   -> showEmpty()
            }
        }
    }

    /**
     * Función 3: Muestra los datos del clima en la interfaz de usuario.
     * Usa polimorfismo para mostrar el resumen con CurrentWeather.
     */
    private fun showWeather(data: WeatherData) {
        binding.progressBar.visibility = View.GONE
        binding.cardWeather.visibility = View.VISIBLE
        binding.tvError.visibility     = View.GONE

        binding.tvCityName.text    = data.cityName
        binding.tvTemperature.text = "%.1f°C".format(data.temperature)
        binding.tvDescription.text = data.description.replaceFirstChar { it.uppercase() }
        binding.tvHumidity.text    = "💧 Humedad: ${data.humidity}%"
        binding.tvFeelsLike.text   = "🌡 Sensación: %.1f°C".format(data.feelsLike)
        binding.tvWind.text        = "💨 Viento: %.1f m/s".format(data.windSpeed)

        // Cargar ícono desde la URL de OpenWeatherMap
        val iconUrl = "https://openweathermap.org/img/wn/${data.icon}@2x.png"
        Glide.with(this)
            .load(iconUrl)
            .into(binding.ivWeatherIcon)

        // Estructura when: cambia el color de fondo según la condición climática
        val bgColor = when {
            data.description.contains("lluvia", ignoreCase = true) ||
            data.description.contains("rain",   ignoreCase = true) ||
            data.description.contains("drizzle",ignoreCase = true) -> "#1565C0"

            data.description.contains("tormenta",  ignoreCase = true) ||
            data.description.contains("storm",     ignoreCase = true) ||
            data.description.contains("thunder",   ignoreCase = true) -> "#212121"

            data.description.contains("nieve",  ignoreCase = true) ||
            data.description.contains("snow",   ignoreCase = true) -> "#78909C"

            data.description.contains("neblina", ignoreCase = true) ||
            data.description.contains("niebla",  ignoreCase = true) ||
            data.description.contains("mist",    ignoreCase = true) ||
            data.description.contains("fog",     ignoreCase = true) -> "#546E7A"

            data.description.contains("nube",   ignoreCase = true) ||
            data.description.contains("cloud",  ignoreCase = true) ||
            data.description.contains("nublado",ignoreCase = true) -> "#455A64"

            else -> "#E65100" // Soleado/despejado: naranja cálido
        }

        binding.cardWeather.setCardBackgroundColor(
            android.graphics.Color.parseColor(bgColor)
        )

        // Polimorfismo: crear objeto CurrentWeather y llamar al método polimórfico
        val currentWeather = CurrentWeather(
            cityName    = data.cityName,
            temperature = data.temperature,
            humidity    = data.humidity,
            icon        = data.icon,
            description = data.description,
            feelsLike   = data.feelsLike,
            windSpeed   = data.windSpeed
        )
        // El método getWeatherSummary() es polimórfico: CurrentWeather tiene su propia versión
        binding.tvSummary.text = currentWeather.getWeatherSummary()
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.cardWeather.visibility = View.GONE
        binding.tvError.visibility     = View.GONE
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.cardWeather.visibility = View.GONE
        binding.tvError.visibility     = View.VISIBLE
        binding.tvError.text           = "⚠️ $message"
    }

    private fun showEmpty() {
        binding.progressBar.visibility = View.GONE
        binding.cardWeather.visibility = View.GONE
        binding.tvError.visibility     = View.GONE
    }

    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.root.windowToken, 0)
    }
}
