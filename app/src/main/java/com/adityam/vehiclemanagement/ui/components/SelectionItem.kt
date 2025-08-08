package com.adityam.vehiclemanagement.ui.components

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class SelectionItem(
    val id: String,
    val title: String,
    val subtitle: String? = null,
    val icon: Int? = null,
    val type: String
): Parcelable
