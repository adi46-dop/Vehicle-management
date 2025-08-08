package com.adityam.vehiclemanagement.ui.addVehicle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adityam.vehiclemanagement.data.database.VehicleDatabase
import com.adityam.vehiclemanagement.data.database.VehicleEntity
import com.adityam.vehiclemanagement.data.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddVehicleViewModel @Inject constructor(private val database: VehicleDatabase) : ViewModel(){
    private val repository: VehicleRepository

    init {
        val vehicleDao = database.vehicleDao()
        repository = VehicleRepository(vehicleDao)
    }

    fun insertVehicle(vehicle: VehicleEntity) {
        viewModelScope.launch {
            repository.insertVehicle(vehicle)
        }
    }
}