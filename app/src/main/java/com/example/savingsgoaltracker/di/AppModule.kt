package com.example.savingsgoaltracker.di

import android.content.Context
import com.example.savingsgoaltracker.repository.SavingsRepository
import com.example.savingsgoaltracker.sharedPref.PrefsManager

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePrefsManager(@ApplicationContext context: Context): PrefsManager {
        return PrefsManager(context)
    }



}
