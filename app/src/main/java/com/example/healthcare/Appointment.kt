package com.example.healthcare

import java.util.Date

data class Appointment(
    val id: Int,
    val doctorName: String,
    val patientName: String,
    val date: Date,
    val time: String,
    val status: String
)
