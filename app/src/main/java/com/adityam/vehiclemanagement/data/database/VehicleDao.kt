package com.adityam.vehiclemanagement.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface VehicleDao {

    @Query("SELECT * FROM vehicles ORDER BY id DESC")
    fun getAllVehicles(): LiveData<List<VehicleEntity>>

    @Query("SELECT COUNT(*) FROM vehicles")
    fun  getTotalVehicleCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM vehicles WHERE isEV = 1")
    fun getTotalEVCount(): LiveData<Int>

    @Insert
    suspend fun insertVehicle(vehicle: VehicleEntity)

    @Delete
    suspend fun deleteVehicle(vehicle: VehicleEntity)

    @Update
    suspend fun updateVehicle(vehicle: VehicleEntity)

    @Query("SELECT * FROM vehicles WHERE brand = :brand ORDER BY id DESC")
    suspend fun getVehiclesByBrand(brand: String): List<VehicleEntity>

    @Query("SELECT * FROM vehicles WHERE fuelType = :fuelType ORDER BY id DESC")
    suspend fun getVehiclesByFuelType(fuelType: String): List<VehicleEntity>

    @Query("SELECT * FROM vehicles WHERE brand = :brand AND fuelType = :fuelType ORDER BY id DESC")
    suspend fun getVehiclesByBrandAndFuelType(brand: String, fuelType: String): List<VehicleEntity>

    @Query("SELECT * FROM vehicles WHERE brand IN (:brands) ORDER BY id DESC")
    suspend fun getVehiclesByBrands(brands: List<String>): List<VehicleEntity>

    // Filter by multiple fuel types
    @Query("SELECT * FROM vehicles WHERE fuelType IN (:fuelTypes) ORDER BY id DESC")
    suspend fun getVehiclesByFuelTypes(fuelTypes: List<String>): List<VehicleEntity>

    // Filter by multiple brands and fuel types
    @Query("SELECT * FROM vehicles WHERE brand IN (:brands) AND fuelType IN (:fuelTypes) ORDER BY id DESC")
    suspend fun getVehiclesByBrandsAndFuelTypes(brands: List<String>, fuelTypes: List<String>): List<VehicleEntity>

    @Query("SELECT * FROM vehicles ORDER BY id DESC")
    fun getAllVehiclesFromFilter(): List<VehicleEntity>

}