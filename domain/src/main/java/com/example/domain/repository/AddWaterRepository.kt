package com.example.domain.repository

import java.time.LocalDate

interface AddWaterRepository {
    suspend fun chooseWaterAmount(date:LocalDate,mlWater: Long)
    suspend fun showWaterDrunk(date: LocalDate): Long
}