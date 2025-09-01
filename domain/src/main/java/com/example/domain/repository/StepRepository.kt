package com.example.domain.repository

interface StepRepository {
    suspend fun getSteps(): Int
    suspend fun updateSteps(steps: Int)
}