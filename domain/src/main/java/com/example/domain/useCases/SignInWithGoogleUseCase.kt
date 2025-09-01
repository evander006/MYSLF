package com.example.domain.useCases

import com.example.domain.models.User
import com.example.domain.repository.GoogleSignUpRepository

class SignInWithGoogleUseCase(
    private val googleSignUpRepository: GoogleSignUpRepository,
) {
    suspend operator fun invoke(idToken: String): User{
        return googleSignUpRepository.signInWithGoogle(idToken)
    }
}