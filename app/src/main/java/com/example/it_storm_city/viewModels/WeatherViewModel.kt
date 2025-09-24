package com.example.it_storm_city.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class WeatherViewModel : ViewModel() {
    private val _uiState = MutableLiveData(WeatherUiState())
    val uiState: LiveData<WeatherUiState> = _uiState

    fun evaluateWeather(city: String, temperature: String) {
        val tempValue = temperature.toIntOrNull() ?: 0
        val assessment = when (tempValue) {
            in -50..14 -> "холодно"
            in 15..24 -> "нормально"
            in 25..50 -> "жарко"
            else -> "катастрофа"
        }

        val newHistoryItem = WeatherHistory(city, tempValue, assessment)
        val currentState = _uiState.value ?: WeatherUiState()
        _uiState.value = currentState.copy(
            isEvaluated = true,
            currentCity = city,
            currentTemperature = tempValue,
            currentAssessment = assessment,
            history = currentState.history + newHistoryItem
        )
    }

    fun resetForm() {
        _uiState.value = _uiState.value?.copy(
            isEvaluated = false,
            currentCity = null,
            currentTemperature = null,
            currentAssessment = null
        )
    }
}

data class WeatherUiState(
    val isEvaluated: Boolean = false,
    val currentCity: String? = null,
    val currentTemperature: Int? = null,
    val currentAssessment: String? = null,
    val history: List<WeatherHistory> = emptyList()
)

data class WeatherHistory(
    val city: String,
    val temperature: Int,
    val assessment: String
)