package com.example.domain.repository

import com.example.domain.models.WeightEntry
import java.time.LocalDate

interface AddWeightRepository{
    suspend fun updateWeight(date: LocalDate,weight:Float, unit: String): WeightEntry
    suspend fun getLatestWeight(date: LocalDate): WeightEntry?
}