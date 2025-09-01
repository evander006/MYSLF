package com.example.myslf.di

import com.example.domain.repository.GoogleSignUpRepository
import com.example.domain.useCases.SignInWithGoogleUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

    @Provides
    fun provideSignInWithGoogleUseCase(
        repository: GoogleSignUpRepository
    ): SignInWithGoogleUseCase = SignInWithGoogleUseCase(repository)
}
