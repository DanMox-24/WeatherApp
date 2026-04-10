# 🌤 WeatherApp — Android

Aplicación Android que muestra el clima en tiempo real consumiendo la API pública de **OpenWeatherMap**.  
Desarrollada en Kotlin siguiendo la arquitectura MVVM con separación de responsabilidades.

---

## 📸 Capturas de pantalla

| Pantalla principal | Clima soleado | Clima lluvioso | Error |
|:---:|:---:|:---:|:---:|
| ![Main](screenshots/main.png) | ![Sunny](screenshots/sunny.png) | ![Rain](screenshots/rain.png) | ![Error](screenshots/error.png) |


---

## ✨ Funcionalidades

- 🔍 Búsqueda de clima por nombre de ciudad
- 🏙️ Lista de ciudades populares con selección rápida (RecyclerView horizontal)
- 🌡 Temperatura actual, sensación térmica, humedad y viento
- 🎨 Fondo dinámico de la card según condición meteorológica
- 🖼 Ícono del clima cargado desde OpenWeatherMap
- ⚠️ Manejo de errores: ciudad no encontrada, sin internet, timeout
- 🔄 Reintento automático en caso de timeout de red

---

## 🏗️ Arquitectura MVVM

```
WeatherApp/
├── model/
│   ├── Weather.kt          ← Clase base abstracta (herencia)
│   ├── CurrentWeather.kt   ← Clase hija (polimorfismo)
│   ├── ForecastWeather.kt  ← Clase hija (polimorfismo)
│   └── WeatherData.kt      ← Data class + modelos de la API
├── api/
│   ├── WeatherApiService.kt ← Interfaz Retrofit
│   └── RetrofitClient.kt    ← Singleton cliente HTTP
├── repository/
│   └── WeatherRepository.kt ← Fuente única de datos
├── viewmodel/
│   └── WeatherViewModel.kt  ← LiveData + lógica de negocio
└── ui/
    ├── MainActivity.kt      ← Solo maneja la UI
    └── CityAdapter.kt       ← Adapter para ciudades populares
```

---

## 📚 Conceptos de POO implementados

| Concepto | Archivo | Descripción |
|---|---|---|
| **Herencia** | `Weather.kt` → `CurrentWeather`, `ForecastWeather` | Clase base abstracta con atributos comunes |
| **Polimorfismo** | `getWeatherSummary()` | Cada subclase implementa el método de forma diferente |
| **Ciclo `for`** | `MainActivity.kt` | Recorre `popularCities` para construir el RecyclerView |
| **Ciclo `while`** | `WeatherRepository.kt` | Reintenta la petición HTTP hasta 2 veces |
| **`when`** | `MainActivity.kt` | Cambia el color de fondo según la condición climática |
| **Data class** | `WeatherData.kt` | Modelo de datos de la app |
| **Funciones** | `fetchWeather()`, `parseWeatherResponse()`, `showWeather()` | Tareas específicas y reutilizables |

---

## 🔧 Configuración del proyecto

### Requisitos
- Android Studio Hedgehog o superior
- JDK 8 o superior
- Conexión a internet (para la API)
- minSdk 24 (Android 7.0)

### Pasos para ejecutar

1. **Clona el repositorio**
   ```bash
   git clone https://github.com/DanMox-24/WeatherApp.git
   ```

2. **Obtén una API Key gratuita**
   - Ve a [openweathermap.org/api](https://openweathermap.org/api)
   - Crea una cuenta gratuita
   - Copia tu API Key (puede tardar ~2 horas en activarse)

3. **Configura la API Key**  
   Abre `app/src/main/java/com/tuusuario/weatherapp/api/RetrofitClient.kt` y reemplaza:
   ```kotlin
   const val API_KEY = "API_KEY"
   ```
   con tu clave real.

4. **Abre en Android Studio**
   - `File → Open` → selecciona la carpeta `WeatherApp`
   - Espera a que Gradle sincronice
   - Ejecuta en un emulador o dispositivo físico

---

## 📡 API utilizada

**OpenWeatherMap — Current Weather Data**  
- URL base: `https://api.openweathermap.org/data/2.5/`  
- Endpoint: `GET /weather?q={ciudad}&appid={key}&units=metric&lang=es`  
- Documentación: [openweathermap.org/current](https://openweathermap.org/current)  
- Plan gratuito: 1.000 llamadas/día

---

## 🛠️ Tecnologías y dependencias

| Librería | Versión | Uso |
|---|---|---|
| Kotlin | 1.9.10 | Lenguaje principal |
| Retrofit | 2.9.0 | Peticiones HTTP a la API |
| Gson Converter | 2.9.0 | Parseo de JSON |
| Coroutines | 1.7.3 | Operaciones asíncronas |
| ViewModel + LiveData | 2.7.0 | Arquitectura MVVM |
| Glide | 4.16.0 | Carga de íconos del clima |
| Material Components | 1.11.0 | UI moderna |

---

## 📁 Estructura de archivos completa

```
WeatherApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/tuusuario/weatherapp/
│   │   │   ├── model/
│   │   │   │   ├── Weather.kt
│   │   │   │   ├── CurrentWeather.kt
│   │   │   │   ├── ForecastWeather.kt
│   │   │   │   └── WeatherData.kt
│   │   │   ├── api/
│   │   │   │   ├── WeatherApiService.kt
│   │   │   │   └── RetrofitClient.kt
│   │   │   ├── repository/
│   │   │   │   └── WeatherRepository.kt
│   │   │   ├── viewmodel/
│   │   │   │   └── WeatherViewModel.kt
│   │   │   └── ui/
│   │   │       ├── MainActivity.kt
│   │   │       └── CityAdapter.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   └── item_city.xml
│   │   │   └── values/
│   │   │       ├── colors.xml
│   │   │       ├── strings.xml
│   │   │       └── themes.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── screenshots/          
├── build.gradle
├── settings.gradle
└── README.md
```

---

## 👤 Autor

**Daniel Mateus**  
[@DanMox-24](https://github.com/DanMox-24)

---

## 📄 Licencia

Este proyecto fue desarrollado con fines académicos.
