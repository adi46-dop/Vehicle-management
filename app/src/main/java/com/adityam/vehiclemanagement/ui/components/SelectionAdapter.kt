package com.adityam.vehiclemanagement.ui.components

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.adityam.vehiclemanagement.R
import com.adityam.vehiclemanagement.databinding.ItemSelectionBinding

class SelectionAdapter(
    private val items: List<SelectionItem>,
    private var selectedItem: SelectionItem?,
    private val onItemClick: (SelectionItem) -> Unit
) : RecyclerView.Adapter<SelectionAdapter.SelectionViewHolder>() {
    private var selectedPosition = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SelectionViewHolder {
        val binding = ItemSelectionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SelectionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SelectionViewHolder, position: Int) {
        val item = items[position]
        val isSelected = selectedItem?.id == item.id
        holder.bind(item, isSelected)
    }

    override fun getItemCount() = items.size

    inner class SelectionViewHolder(private val binding: ItemSelectionBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SelectionItem, isSelected: Boolean) {
            binding.tvTitle.text = item.title

            // Show/hide subtitle
            if (item.subtitle != null) {
                binding.tvSubtitle.text = item.subtitle
                binding.tvSubtitle.visibility = android.view.View.VISIBLE
            } else {
                binding.tvSubtitle.visibility = android.view.View.GONE
            }

            if (item.icon != null) {
                binding.ivIcon.setImageResource(item.icon)
                binding.ivIcon.visibility = android.view.View.VISIBLE
            } else {
                binding.ivIcon.visibility = android.view.View.GONE
            }

            val isSelected = position == selectedPosition
            binding.radioButton.isChecked = isSelected

            if (isSelected) {
                binding.itemContainer.setBackgroundResource(R.drawable.item_background_selected)
            } else {
                binding.itemContainer.setBackgroundResource(R.drawable.item_background_default)
            }

            binding.root.setOnClickListener {
                selectedItem = item
                onItemClick(item)
                notifyDataSetChanged()
            }

            binding.radioButton.setOnClickListener {
                selectedItem = item
                onItemClick(item)
                notifyDataSetChanged()
            }
        }
    }
}