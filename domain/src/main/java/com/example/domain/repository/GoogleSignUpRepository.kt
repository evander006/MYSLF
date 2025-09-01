package com.example.domain.repository

import com.example.domain.models.User

interface GoogleSignUpRepository {
    suspend fun signInWithGoogle(idToken: String): User
}