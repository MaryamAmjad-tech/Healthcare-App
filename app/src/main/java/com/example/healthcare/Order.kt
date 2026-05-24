package com.example.healthcare

data class Order(
    val id: Int,
    val username: String,
    val medicineName: String,
    val quantity: Int,
    val price: Double
)
