package com.adityam.vehiclemanagement.ui.components

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.adityam.vehiclemanagement.databinding.BottomSheetSelectionBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SelectionBottomSheet: BottomSheetDialogFragment() {

    private var _binding: BottomSheetSelectionBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: SelectionAdapter
    private var onItemSelected: ((SelectionItem) -> Unit)? = null

    companion object {
        const val TYPE_BRAND = "brand"
        const val TYPE_MODEL = "model"
        const val TYPE_FUEL_TYPE = "fuel_type"

        fun newInstance(
            title: String,
            items: List<SelectionItem>,
            selectedItem: SelectionItem? = null,
            onItemSelected: (SelectionItem) -> Unit
        ): SelectionBottomSheet {
            return SelectionBottomSheet().apply {
                arguments = Bundle().apply {
                    putString("title", title)
                    putParcelableArrayList("items", ArrayList(items))
                    putParcelable("selected_item", selectedItem)
                }
                this.onItemSelected = onItemSelected
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetSelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = arguments?.getString("title") ?: ""
        val items = arguments?.getParcelableArrayList<SelectionItem>("items") ?: arrayListOf()
        val selectedItem = arguments?.getParcelable<SelectionItem>("selected_item")

        setupBottomSheet(title, items, selectedItem)
    }

    private fun setupBottomSheet(
        title: String,
        items: List<SelectionItem>,
        selectedItem: SelectionItem?
    ) {
        binding.tvTitle.text = title

        adapter = SelectionAdapter(items, selectedItem) { item ->
            onItemSelected?.invoke(item)
            dismiss()
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@SelectionBottomSheet.adapter
        }

        binding.btnClose.setOnClickListener {
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}