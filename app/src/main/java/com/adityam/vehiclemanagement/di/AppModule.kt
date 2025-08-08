package com.adityam.vehiclemanagement.di

import android.content.Context
import androidx.room.Room
import com.adityam.vehiclemanagement.data.database.VehicleDatabase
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
    fun provideVehicleDatabase(@ApplicationContext context: Context): VehicleDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            VehicleDatabase::class.java,
            "vehicle_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideVehicleDao(vehicleDatabase: VehicleDatabase) = vehicleDatabase.vehicleDao()
}