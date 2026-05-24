package com.example.healthcare

data class LabTestOrder(
    val id: Int,
    val username: String,
    val labTestName: String,
    val date: String,
    val time: String,
    val homeSample: Boolean,
    val price: Double
)
