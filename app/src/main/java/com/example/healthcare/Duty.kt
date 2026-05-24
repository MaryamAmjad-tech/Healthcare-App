package com.example.healthcare

import java.util.Date

data class Duty(val id: Int, val doctorId: Int, val date: Date, val shift: String, val status: String)
