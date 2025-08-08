package com.adityam.vehiclemanagement.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehicles")
data class VehicleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val brand: String,
    val model: String,
    val fuelType: String,
    val vehicleNumber: String,
    val yearOfPurchase: Int,
    val ownerName: String,
    val isEV: Boolean = fuelType.equals("Electric", ignoreCase = true)
)