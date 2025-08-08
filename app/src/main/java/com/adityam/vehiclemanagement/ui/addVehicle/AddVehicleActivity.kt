package com.adityam.vehiclemanagement.ui.addVehicle

import android.os.Bundle
import android.text.Editable
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.adityam.vehiclemanagement.R
import com.adityam.vehiclemanagement.data.database.VehicleEntity
import com.adityam.vehiclemanagement.databinding.ActivityAddVehicleBinding
import com.adityam.vehiclemanagement.ui.components.SelectionBottomSheet
import com.adityam.vehiclemanagement.ui.components.SelectionDataProvider
import com.adityam.vehiclemanagement.ui.components.SelectionItem
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddVehicleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddVehicleBinding

    private var selectedBrand: SelectionItem? = null
    private var selectedModel: SelectionItem? = null
    private var selectedFuelType: SelectionItem? = null
    private val addVehicleViewModel: AddVehicleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddVehicleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupClickListeners()

        binding.brandDropdown.setText("\u200B") // zero-width space
        binding.modelDropdown.setText("\u200B")
        binding.fuelTypeDropdown.setText("\u200B")
        binding.vehicleNumberEditText.setText("\u200B")
        binding.yearOfPurchaseDropdown.setText("\u200B")
        binding.ownerNameEditText.setText("\u200B")


    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.addVehicleButton.setOnClickListener {
            addNewVehicle()
        }

        // Brand selection
        binding.brandDropdown.setOnClickListener {
            showBrandSelection()
        }

        // Model selection
        binding.modelDropdown.setOnClickListener {
            if (selectedBrand != null) {
                showModelSelection()
            } else {
                Toast.makeText(this, "Please select brand first", Toast.LENGTH_SHORT).show()
            }
        }

        // Fuel type selection
        binding.fuelTypeDropdown.setOnClickListener {
            showFuelTypeSelection()
        }
    }

    private fun addNewVehicle() {
        val brand = selectedBrand?.title ?: ""
        val model = selectedModel?.title ?: ""
        val fuelType = selectedFuelType?.title ?: ""
        val vehicleNumber = binding.vehicleNumberEditText.text.toString()
        val yearOfPurchase = binding.yearOfPurchaseDropdown.text.toString().trim()
        val ownerName = binding.ownerNameEditText.text.toString()

        if (brand.isEmpty() || model.isEmpty() || fuelType.isEmpty() || vehicleNumber.isEmpty() || yearOfPurchase.isEmpty() || ownerName.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        } else {
            val cleanedInput = yearOfPurchase.replace("\\D".toRegex(), "")
            val year = cleanedInput.toIntOrNull()
            if (year == null || year !in 1800..2024) {
                Log.d("MyTesting", "addNewVehicle: year $year")
                Toast.makeText(this@AddVehicleActivity, "Please enter a valid year", Toast.LENGTH_SHORT).show()
                return
            }
            val vehicle = VehicleEntity(
                brand = brand,
                model = model,
                fuelType = fuelType,
                vehicleNumber = vehicleNumber,
                yearOfPurchase = year,
                ownerName = ownerName
            )
            addVehicleViewModel.insertVehicle(vehicle)
            Toast.makeText(this, "Vehicle added successfully", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun showBrandSelection() {
        val brands = SelectionDataProvider.getBrandItems()
        val bottomSheet = SelectionBottomSheet.newInstance(
            title = "Select Vehicle Brand",
            items = brands,
            selectedItem = selectedBrand
        ) { selectedItem ->
            selectedBrand = selectedItem
            binding.brandDropdown.text = Editable.Factory.getInstance().newEditable(selectedItem.title)
            binding.brandDropdown.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_keyboard_arrow_down_24, 0)

        }

        bottomSheet.show(supportFragmentManager, "brand_selection")
    }

    private fun showModelSelection() {
        val models = SelectionDataProvider.getModelItems(selectedBrand?.id ?: "")
        if (models.isEmpty()) {
            Toast.makeText(this, "No models available for selected brand", Toast.LENGTH_SHORT).show()
            return
        }

        val bottomSheet = SelectionBottomSheet.newInstance(
            title = "Select Vehicle Model",
            items = models,
            selectedItem = selectedModel
        ) { selectedItem ->
            selectedModel = selectedItem
            binding.modelDropdown.text = Editable.Factory.getInstance().newEditable(selectedItem.title)
        }

        bottomSheet.show(supportFragmentManager, "model_selection")
    }

    private fun showFuelTypeSelection() {
        val fuelTypes = SelectionDataProvider.getFuelTypeItems()
        val bottomSheet = SelectionBottomSheet.newInstance(
            title = "Select Fuel Type",
            items = fuelTypes,
            selectedItem = selectedFuelType
        ) { selectedItem ->
            selectedFuelType = selectedItem
            binding.fuelTypeDropdown.text = Editable.Factory.getInstance().newEditable(selectedItem.title)

        }

        bottomSheet.show(supportFragmentManager, "fuel_type_selection")
    }

}