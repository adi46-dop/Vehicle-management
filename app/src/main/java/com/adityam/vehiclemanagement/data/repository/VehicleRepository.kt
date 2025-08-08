package com.adityam.vehiclemanagement.data.repository

import androidx.lifecycle.LiveData
import com.adityam.vehiclemanagement.data.database.VehicleDao
import com.adityam.vehiclemanagement.data.database.VehicleEntity
import javax.inject.Inject

class VehicleRepository @Inject constructor(private val vehicleDao: VehicleDao) {

    fun getAllVehicles(): LiveData<List<VehicleEntity>> = vehicleDao.getAllVehicles()

    fun getAllVehiclesFromFilter(): List<VehicleEntity> = vehicleDao.getAllVehiclesFromFilter()

    fun getTotalVehicleCount(): LiveData<Int> = vehicleDao.getTotalVehicleCount()

    fun getTotalEVCount(): LiveData<Int> = vehicleDao.getTotalEVCount()

    suspend fun insertVehicle(vehicle: VehicleEntity) {
        vehicleDao.insertVehicle(vehicle)
    }

    suspend fun deleteVehicle(vehicle: VehicleEntity) {
        vehicleDao.deleteVehicle(vehicle)
    }

    suspend fun updateVehicle(vehicle: VehicleEntity) {
        vehicleDao.updateVehicle(vehicle)
    }

    suspend fun getFilteredVehicles(
        selectedBrands: List<String>,
        selectedFuelTypes: List<String>
    ): List<VehicleEntity> {
        return when {
            selectedBrands.isEmpty() && selectedFuelTypes.isEmpty() -> {
                // No filters applied, return all vehicles
                vehicleDao.getAllVehiclesFromFilter()
            }

            selectedBrands.isNotEmpty() && selectedFuelTypes.isEmpty() -> {
                // Only brand filter applied
                vehicleDao.getVehiclesByBrands(selectedBrands)
            }

            selectedBrands.isEmpty() && selectedFuelTypes.isNotEmpty() -> {
                // Only fuel type filter applied
                vehicleDao.getVehiclesByFuelTypes(selectedFuelTypes)
            }

            else -> {
                // Both filters applied
                vehicleDao.getVehiclesByBrandsAndFuelTypes(selectedBrands, selectedFuelTypes)
            }
        }
    }
}