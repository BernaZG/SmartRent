package com.example.smartrent.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Car(
    val id: Int,
    val brand: String,
    val model: String,
    val pricePerDay: Double,
    val imageUrl: String? = null,
    val available: Boolean = true
) : Parcelable