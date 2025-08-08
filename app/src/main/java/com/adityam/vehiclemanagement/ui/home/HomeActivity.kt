package com.adityam.vehiclemanagement.ui.home

import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.adityam.vehiclemanagement.R
import com.adityam.vehiclemanagement.data.database.VehicleEntity
import com.adityam.vehiclemanagement.databinding.ActivityHomeBinding
import com.adityam.vehiclemanagement.ui.addVehicle.AddVehicleActivity
import dagger.hilt.android.AndroidEntryPoint
import androidx.core.graphics.toColorInt
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.adityam.vehiclemanagement.ui.components.FilterBottomSheetFragment
import com.adityam.vehiclemanagement.utils.setStatusBarColor
import com.adityam.vehiclemanagement.utils.setStatusBarColorAndAppearance

@AndroidEntryPoint
class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var vehicleAdapter: VehicleAdapter
    private val homeViewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.setStatusBarColorAndAppearance("#162D58",false)
//        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupRecyclerView()

        setOnClickListener()
        observeVehicles()

    }

    private fun observeVehicles() {
        homeViewModel.allVehicles.observe(this) { vehicles ->
            vehicleAdapter.submitList(vehicles)

            if (vehicles.isEmpty()) {
                binding.vehicleRecyclerView.visibility = View.GONE
            } else {
                binding.vehicleRecyclerView.visibility = View.VISIBLE
            }
        }

        homeViewModel.totalVehicleCount.observe(this) { count ->
            binding.tvTotalVehicles.text = count.toString()
        }

        homeViewModel.totalEVCount.observe(this) { evCount ->
            binding.tvTotalEVs.text = evCount.toString()
        }

        homeViewModel.filteredVehicles.observe(this) { filteredVehicles ->
            vehicleAdapter.submitList(filteredVehicles)
        }
    }

    private fun setOnClickListener() {
        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddVehicleActivity::class.java))
        }

        binding.textFilter.setOnClickListener {
            val filterBottomSheet = FilterBottomSheetFragment.newInstance()
            filterBottomSheet.show(supportFragmentManager, FilterBottomSheetFragment.TAG)
            filterBottomSheet.onFilterApplied = { brands, fuelTypes ->
                homeViewModel.applyFilters(brands, fuelTypes)
            }
            filterBottomSheet.onClearApplied = {
                homeViewModel.clearFilters()
                homeViewModel.allVehicles.observe(this) { vehicles ->
                    vehicleAdapter.submitList(vehicles)
                }
            }
        }
    }

    private fun setupRecyclerView() {
        vehicleAdapter = VehicleAdapter()
        binding.vehicleRecyclerView.apply {
            adapter = vehicleAdapter
            layoutManager = LinearLayoutManager(this@HomeActivity)
        }
    }
}