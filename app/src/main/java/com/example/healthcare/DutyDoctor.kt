package com.example.healthcare

import java.util.Date

data class DutyDoctor(
    val id: Int,
    val doctorName: String,
    val date: Date,
    val shift: String,
    val status: String
)
