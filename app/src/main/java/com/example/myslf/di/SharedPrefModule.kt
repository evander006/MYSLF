package com.example.myslf.di

import android.content.Context
import android.content.SharedPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.internal.Contexts
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

//@Module
//@InstallIn(SingletonComponent::class)
//object PreferencesModule{
//    @Provides
//    @Singleton
//    fun providesSharedPreferences(@ApplicationContext context: Context): SharedPreferences{
//        return context.getSharedPreferences("step_pref", Context.MODE_PRIVATE)
//    }
//}