package com.example.myslf.presentation.addScreens.addWater

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.addOnes.AddWaterRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate


@HiltViewModel
class AddWaterViewModel @Inject constructor(
    private val addWaterRepositoryImpl: AddWaterRepositoryImpl
): ViewModel() {
    private val _chosenWaterAmount= MutableStateFlow(0L)
    val chosenWaterAmount=_chosenWaterAmount.asStateFlow()
    private val _allWaterDrunk= MutableStateFlow(0L)
    val allWaterDrunk=_allWaterDrunk
        .onStart { showWaterDrunk(date = LocalDate.now()) }
        .stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5_000), initialValue = null)

    fun setChosenWaterAmount(ml: Long) {
        _chosenWaterAmount.value = ml
    }
    fun incrementWaterAmount(date: LocalDate){
        viewModelScope.launch {
            val ml=_chosenWaterAmount.value
            addWaterRepositoryImpl.chooseWaterAmount(date,ml)
            _allWaterDrunk.value+=ml
        }
    }

    fun showWaterDrunk(date: LocalDate){
        viewModelScope.launch {
            _allWaterDrunk.value=addWaterRepositoryImpl.showWaterDrunk(date)
        }
    }
}