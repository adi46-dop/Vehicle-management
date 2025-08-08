package com.adityam.vehiclemanagement.ui.components

import com.adityam.vehiclemanagement.R
object SelectionDataProvider {

    fun getBrandItems(): List<SelectionItem> {
        return listOf(
            SelectionItem("tata", "Tata", "Four Wheeler", R.drawable.tata_img, SelectionBottomSheet.TYPE_BRAND),
            SelectionItem("honda", "Honda", "Two Wheeler", R.drawable.honda_img, SelectionBottomSheet.TYPE_BRAND),
            SelectionItem("hero", "Hero", "Two Wheeler", R.drawable.hero_img, SelectionBottomSheet.TYPE_BRAND),
            SelectionItem("bajaj", "Bajaj", "Two Wheeler", R.drawable.bajaj_img, SelectionBottomSheet.TYPE_BRAND),
            SelectionItem("yamaha", "Yamaha", "Two Wheeler", R.drawable.yamaha_img, SelectionBottomSheet.TYPE_BRAND),
            SelectionItem("other", "Other", null, null, SelectionBottomSheet.TYPE_BRAND)
        )
    }

    fun getModelItems(brand: String): List<SelectionItem> {
        return when (brand.lowercase()) {
            "honda" -> listOf(
                SelectionItem("activa_4g", "Activa 4G", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("activa_5g", "Activa 5G", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("activa_6g", "Activa 6G", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("activa_125", "Activa 125", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("activa_125_bs6", "Activa 125 BS6", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("activa_h_smart", "Activa H-Smart", null, null, SelectionBottomSheet.TYPE_MODEL)
            )
            "tata" -> listOf(
                SelectionItem("nexon_xm", "Nexon XM", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("harrier", "Harrier", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("safari", "Safari", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("punch", "Punch", null, null, SelectionBottomSheet.TYPE_MODEL)
            )
            "bajaj" -> listOf(
                SelectionItem("pulsar_150", "Pulsar 150", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("pulsar_220", "Pulsar 220", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("avenger", "Avenger", null, null, SelectionBottomSheet.TYPE_MODEL),
                SelectionItem("ct_100", "CT 100", null, null, SelectionBottomSheet.TYPE_MODEL)
            )
            else -> emptyList()
        }
    }
    fun getFuelTypeItems(): List<SelectionItem> {
        return listOf(
            SelectionItem("petrol", "Petrol", null, null, SelectionBottomSheet.TYPE_FUEL_TYPE),
            SelectionItem("electric", "Electric", null, null, SelectionBottomSheet.TYPE_FUEL_TYPE),
            SelectionItem("diesel", "Diesel", null, null, SelectionBottomSheet.TYPE_FUEL_TYPE),
            SelectionItem("cng", "CNG", null, null, SelectionBottomSheet.TYPE_FUEL_TYPE)
        )
    }

}