package com.adityam.vehiclemanagement.ui.home

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adityam.vehiclemanagement.data.database.VehicleDatabase
import com.adityam.vehiclemanagement.data.database.VehicleEntity
import com.adityam.vehiclemanagement.data.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val database: VehicleDatabase) : ViewModel(){
    private val repository: VehicleRepository
    val allVehicles: LiveData<List<VehicleEntity>>
    val totalVehicleCount: LiveData<Int>
    val totalEVCount: LiveData<Int>

    private val _filteredVehicles = MutableLiveData<List<VehicleEntity>>()
    val filteredVehicles: LiveData<List<VehicleEntity>> = _filteredVehicles

    private val _selectedBrands = MutableLiveData<List<String>>(emptyList())
    val selectedBrands: LiveData<List<String>> = _selectedBrands

    private val _selectedFuelTypes = MutableLiveData<List<String>>(emptyList())
    val selectedFuelTypes: LiveData<List<String>> = _selectedFuelTypes

    init {
        val vehicleDao = database.vehicleDao()
        repository = VehicleRepository(vehicleDao)
        allVehicles = repository.getAllVehicles()
        totalVehicleCount = repository.getTotalVehicleCount()
        totalEVCount = repository.getTotalEVCount()
    }

    // Apply filters
    fun applyFilters(brands: List<String>, fuelTypes: List<String>) {
        _selectedBrands.value = brands
        _selectedFuelTypes.value = fuelTypes

        viewModelScope.launch {
            try {
                val filteredList = repository.getFilteredVehicles(brands, fuelTypes)
                _filteredVehicles.postValue(filteredList)
            } catch (e: Exception) {
                Log.e("VehicleViewModel", "Error applying filters", e)
            }
        }
    }

    // Clear all filters
    fun clearFilters() {
        _selectedBrands.value = emptyList()
        _selectedFuelTypes.value = emptyList()

        viewModelScope.launch {
            try {
                val allVehicles = repository.getAllVehiclesFromFilter()
                _filteredVehicles.postValue(allVehicles)
            } catch (e: Exception) {
                Log.e("VehicleViewModel", "Error clearing filters", e)
            }
        }
    }

    // Get all unique brands for filter options
    fun getAllBrands(): LiveData<List<String>> {
        val brandsLiveData = MutableLiveData<List<String>>()
        viewModelScope.launch {
            try {
                val vehicles = repository.getAllVehiclesFromFilter()
                val uniqueBrands = vehicles.map { it.brand }.distinct().sorted()
                brandsLiveData.postValue(uniqueBrands)
            } catch (e: Exception) {
                Log.e("VehicleViewModel", "Error getting brands", e)
            }
        }
        return brandsLiveData
    }

    // Get all unique fuel types for filter options
    fun getAllFuelTypes(): LiveData<List<String>> {
        val fuelTypesLiveData = MutableLiveData<List<String>>()
        viewModelScope.launch {
            try {
                val vehicles = repository.getAllVehiclesFromFilter()
                val uniqueFuelTypes = vehicles.map { it.fuelType }.distinct().sorted()
                fuelTypesLiveData.postValue(uniqueFuelTypes)
            } catch (e: Exception) {
                Log.e("VehicleViewModel", "Error getting fuel types", e)
            }
        }
        return fuelTypesLiveData
    }
}