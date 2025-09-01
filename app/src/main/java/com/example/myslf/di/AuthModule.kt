package com.example.myslf.di

import com.example.data.repository.AuthRepositoryImpl
import com.example.domain.repository.GoogleSignUpRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
object AuthModule {

    @Provides
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    fun provideAuthRepository(
        firebaseAuth: FirebaseAuth
    ): GoogleSignUpRepository = AuthRepositoryImpl(firebaseAuth)
}

