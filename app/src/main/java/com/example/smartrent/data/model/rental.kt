package com.example.smartrent.data.model

data class Rental(
    val rentalId: Int = 0,
    val carId: Int,
    val userName: String,
    val startDate: String,
    val endDate: String
)