package com.arogyasnidhi.app.di

import android.content.Context
import androidx.room.Room
import com.arogyasnidhi.app.data.local.AppDatabase
import com.arogyasnidhi.app.data.preferences.UserPreferences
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
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "arogya_nidhi_db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides @Singleton fun provideSchemeDao(db: AppDatabase) = db.schemeDao()
    @Provides @Singleton fun provideHospitalDao(db: AppDatabase) = db.hospitalDao()
    @Provides @Singleton fun provideDocumentDao(db: AppDatabase) = db.documentDao()
    @Provides @Singleton fun provideChatDao(db: AppDatabase) = db.chatDao()

    @Provides
    @Singleton
    fun provideUserPreferences(@ApplicationContext context: Context) = UserPreferences(context)
}