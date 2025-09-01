package com.example.myslf.presentation.addScreens.addWeight

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.ui.unit.TextUnit
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.repository.addOnes.AddWeightRepositoryImpl
import com.example.domain.models.WeightEntry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class AddWeightViewModel @Inject constructor(
    private val addWeightRepositoryImpl: AddWeightRepositoryImpl
): ViewModel() {
    private val _chosenWeight = MutableStateFlow<WeightEntry?>(null)
    val chosenWeight: StateFlow<WeightEntry?> = _chosenWeight

    fun updateWeight(date: LocalDate,kg:Int, decimal:Int, unit: String){
        val fullWeight = "$kg.$decimal".toFloat()

        viewModelScope.launch {
            val savedWeight=addWeightRepositoryImpl.updateWeight(date, fullWeight, unit)
            _chosenWeight.value=savedWeight
        }
    }
    fun loadWeightForDate(date: LocalDate){
        viewModelScope.launch {
            val weight=addWeightRepositoryImpl.getLatestWeight(date)
            _chosenWeight.value=weight
        }
    }
}