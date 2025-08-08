package com.adityam.vehiclemanagement.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.adityam.vehiclemanagement.data.database.VehicleEntity
import java.util.*
import com.adityam.vehiclemanagement.R

class VehicleAdapter : RecyclerView.Adapter<VehicleAdapter.VehicleViewHolder>() {

    private var vehicles = emptyList<VehicleEntity>()

    class VehicleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvModelName: TextView = itemView.findViewById(R.id.tvModelName)
        val tvBrandName: TextView = itemView.findViewById(R.id.tvBrandName)
        val tvVehicleNumber: TextView = itemView.findViewById(R.id.tvVehicleNumber)
        val tvFuelType: TextView = itemView.findViewById(R.id.tvFuelType)
        val tvYear: TextView = itemView.findViewById(R.id.tvYear)
        val tvYearDetails: TextView = itemView.findViewById(R.id.tvYearDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VehicleViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vehicle, parent, false)
        return VehicleViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: VehicleViewHolder, position: Int) {
        val currentVehicle = vehicles[position]

        holder.tvModelName.text = currentVehicle.model
        holder.tvBrandName.text = currentVehicle.brand
        holder.tvVehicleNumber.text = currentVehicle.vehicleNumber
        holder.tvFuelType.text = currentVehicle.fuelType
        holder.tvYear.text = currentVehicle.yearOfPurchase.toString()

        // Calculate years and months passed
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1
        val purchaseYear = currentVehicle.yearOfPurchase ?: currentYear

        val yearsPassed = currentYear - purchaseYear
        val monthsPassed = when {
            yearsPassed > 0 -> {
                val totalMonths = yearsPassed * 12 + (currentMonth - 1)
                val years = totalMonths / 12
                val months = totalMonths % 12
                "${years} years ${months} months"
            }
            else -> "Less than a year"
        }

        holder.tvYearDetails.text = monthsPassed
    }

    override fun getItemCount() = vehicles.size

    fun submitList(newList: List<VehicleEntity>) {
        val diffResult = DiffUtil.calculateDiff(object : DiffUtil.Callback() {
            override fun getOldListSize() = vehicles.size
            override fun getNewListSize() = newList.size

            override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
                return vehicles[oldItemPosition].id == newList[newItemPosition].id
            }

            override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
                return vehicles[oldItemPosition] == newList[newItemPosition]
            }
        })

        vehicles = newList
        diffResult.dispatchUpdatesTo(this)
    }

}