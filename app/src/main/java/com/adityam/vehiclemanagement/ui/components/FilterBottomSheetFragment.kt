package com.adityam.vehiclemanagement.ui.components

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import com.adityam.vehiclemanagement.R
import com.adityam.vehiclemanagement.databinding.LayoutFilterBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class FilterBottomSheetFragment: BottomSheetDialogFragment() {
    private var _binding: LayoutFilterBottomSheetBinding? = null
    private val binding get() = _binding!!

    private val selectedBrands = mutableSetOf<String>()
    private val selectedFuelTypes = mutableSetOf<String>()

    var onFilterApplied: ((List<String>, List<String>) -> Unit)? = null
    var onClearApplied: (() -> Unit)? = null

    companion object {
        const val TAG = "FilterBottomSheetFragment"

        fun newInstance(): FilterBottomSheetFragment {
            return FilterBottomSheetFragment()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = LayoutFilterBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupBottomSheet()
        setupClickListeners()
        showBrandOptions() // Show brand options by default
    }

    private fun setupBottomSheet() {
        val bottomSheetBehavior = BottomSheetBehavior.from(view?.parent as View)
        bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
        bottomSheetBehavior.skipCollapsed = true
    }

    private fun setupClickListeners() {
        // Category selection
        binding.tvBrandCategory.setOnClickListener {
            showBrandOptions()
        }

        binding.tvFuelTypeCategory.setOnClickListener {
            showFuelTypeOptions()
        }

        // Brand checkboxes
        binding.cbTata.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedBrands, "Tata", isChecked)
        }
        binding.cbHonda.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedBrands, "Honda", isChecked)
        }
        binding.cbHero.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedBrands, "Hero", isChecked)
        }
        binding.cbBajaj.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedBrands, "Bajaj", isChecked)
        }
        binding.cbYamaha.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedBrands, "Yamaha", isChecked)
        }
        binding.cbOther.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedBrands, "Other", isChecked)
        }

        // Fuel type checkboxes
        binding.cbPetrol.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedFuelTypes, "Petrol", isChecked)
        }
        binding.cbElectric.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedFuelTypes, "Electric", isChecked)
        }
        binding.cbDiesel.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedFuelTypes, "Diesel", isChecked)
        }
        binding.cbCNG.setOnCheckedChangeListener { _, isChecked ->
            updateSelection(selectedFuelTypes, "CNG", isChecked)
        }

        // Action buttons
        binding.btnApply.setOnClickListener {
            applyFilters()
        }

        binding.btnClearAll.setOnClickListener {
            clearAllFilters()
        }

        binding.btnClose.setOnClickListener {
            dismiss()
        }
    }

    private fun showBrandOptions() {
        // Update category selection visual state
        binding.tvBrandCategory.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary_blue))
        binding.tvBrandCategory.setTypeface(null, Typeface.BOLD)
        binding.tvFuelTypeCategory.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_primary))
        binding.tvFuelTypeCategory.setTypeface(null, Typeface.NORMAL)

        // Show/hide containers
        binding.brandOptionsContainer.visibility = View.VISIBLE
        binding.fuelTypeOptionsContainer.visibility = View.GONE
    }

    private fun showFuelTypeOptions() {
        // Update category selection visual state
        binding.tvFuelTypeCategory.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary_blue))
        binding.tvFuelTypeCategory.setTypeface(null, Typeface.BOLD)
        binding.tvBrandCategory.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_primary))
        binding.tvBrandCategory.setTypeface(null, Typeface.NORMAL)

        // Show/hide containers
        binding.brandOptionsContainer.visibility = View.GONE
        binding.fuelTypeOptionsContainer.visibility = View.VISIBLE
    }
    private fun updateSelection(set: MutableSet<String>, item: String, isSelected: Boolean) {
        if (isSelected) {
            set.add(item)
        } else {
            set.remove(item)
        }
    }

    private fun applyFilters() {
        onFilterApplied?.invoke(selectedBrands.toList(), selectedFuelTypes.toList())
        dismiss()
    }

    private fun clearAllFilters() {
        onClearApplied?.invoke()
        selectedBrands.clear()
        selectedFuelTypes.clear()

        // Uncheck all checkboxes
        binding.cbTata.isChecked = false
        binding.cbHonda.isChecked = false
        binding.cbHero.isChecked = false
        binding.cbBajaj.isChecked = false
        binding.cbYamaha.isChecked = false
        binding.cbOther.isChecked = false

        binding.cbPetrol.isChecked = false
        binding.cbElectric.isChecked = false
        binding.cbDiesel.isChecked = false
        binding.cbCNG.isChecked = false
    }

    fun setCurrentFilters(brands: List<String>, fuelTypes: List<String>) {
        selectedBrands.clear()
        selectedBrands.addAll(brands)
        selectedFuelTypes.clear()
        selectedFuelTypes.addAll(fuelTypes)

        // Update UI if view is already created
        _binding?.let { updateCheckboxes() }
    }

    private fun updateCheckboxes() {
        binding.cbTata.isChecked = selectedBrands.contains("Tata")
        binding.cbHonda.isChecked = selectedBrands.contains("Honda")
        binding.cbHero.isChecked = selectedBrands.contains("Hero")
        binding.cbBajaj.isChecked = selectedBrands.contains("Bajaj")
        binding.cbYamaha.isChecked = selectedBrands.contains("Yamaha")
        binding.cbOther.isChecked = selectedBrands.contains("Other")

        binding.cbPetrol.isChecked = selectedFuelTypes.contains("Petrol")
        binding.cbElectric.isChecked = selectedFuelTypes.contains("Electric")
        binding.cbDiesel.isChecked = selectedFuelTypes.contains("Diesel")
        binding.cbCNG.isChecked = selectedFuelTypes.contains("CNG")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}