package com.example.myslf.presentation.home

import android.content.SharedPreferences
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.repository.stepCounter.repository.StepsRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate


@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class StepsViewModel @Inject constructor(
    private val repository: StepsRepositoryImpl
) : ViewModel(), SensorEventListener {

    private val _stepsForSelectedDate = MutableStateFlow(0L)
    val stepsForSelectedDate: StateFlow<Long> = _stepsForSelectedDate

    private var lastSensorValue: Float = -1f // последнее значение сенсора

    init {
        loadSteps(LocalDate.now())
        viewModelScope.launch {
            lastSensorValue = repository.getLastSensorValue()
        }
    }

    fun loadSteps(date: LocalDate) {
        viewModelScope.launch {
            val steps = repository.loadStepsForDate(date)
            _stepsForSelectedDate.value = steps
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event?.let {
            val current = it.values[0]
            if (lastSensorValue < 0f) {
                lastSensorValue = current
                return
            }

            val delta = current - lastSensorValue
            if (delta > 0) {
                viewModelScope.launch {
                    repository.storeSteps(delta.toLong(), current)
                    loadSteps(LocalDate.now())
                }
            }
            lastSensorValue = current
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
