package com.example.healthcare

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class BookAppointmentActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var sessionManager: SessionManager
    private lateinit var doctorNameTextView: TextView
    private lateinit var selectedDateTextView: TextView
    private lateinit var selectedTimeTextView: TextView

    private var doctorUsername: String? = null
    private var selectedDate: String? = null
    private var selectedTime: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        doctorNameTextView = findViewById(R.id.textViewDoctorName)
        selectedDateTextView = findViewById(R.id.textViewSelectedDate)
        selectedTimeTextView = findViewById(R.id.textViewSelectedTime)

        doctorUsername = intent.getStringExtra("DOCTOR_USERNAME")
        if (doctorUsername == null) {
            Toast.makeText(this, "Error: Doctor not specified", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        val doctor = db.getDoctorByUsername(doctorUsername!!)
        if (doctor == null) {
            Toast.makeText(this, "Error: Doctor not found in database", Toast.LENGTH_LONG).show()
            finish()
            return
        }
        doctorNameTextView.text = doctor.name

        val selectDateButton: Button = findViewById(R.id.buttonSelectDate)
        selectDateButton.setOnClickListener {
            showDatePicker()
        }

        val selectTimeButton: Button = findViewById(R.id.buttonSelectTime)
        selectTimeButton.setOnClickListener {
            showTimePicker()
        }

        val bookAppointmentButton: Button = findViewById(R.id.buttonBookAppointment)
        bookAppointmentButton.setOnClickListener {
            bookAppointment()
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            val calendar = Calendar.getInstance()
            calendar.set(selectedYear, selectedMonth, selectedDay)
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            selectedDate = dateFormat.format(calendar.time)
            selectedDateTextView.text = selectedDate
        }, year, month, day)

        datePickerDialog.show()
    }

    private fun showTimePicker() {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR)
        val minute = calendar.get(Calendar.MINUTE)

        val timePickerDialog = TimePickerDialog(this, { _, selectedHour, selectedMinute ->
            val amPm: String
            val hourOfDay: Int

            if (selectedHour >= 12) {
                amPm = "PM"
                hourOfDay = if (selectedHour > 12) selectedHour - 12 else selectedHour
            } else {
                amPm = "AM"
                hourOfDay = if (selectedHour == 0) 12 else selectedHour
            }

            selectedTime = String.format("%02d:%02d %s", hourOfDay, selectedMinute, amPm)
            selectedTimeTextView.text = selectedTime
        }, hour, minute, false)

        timePickerDialog.show()
    }

    private fun bookAppointment() {
        if (doctorUsername != null && selectedDate != null && selectedTime != null) {
            if (db.isDoctorAvailable(doctorNameTextView.text.toString(), selectedDate!!, selectedTime!!)) {
                val patientName = sessionManager.getUsername()
                db.addAppointment(doctorNameTextView.text.toString(), patientName, selectedDate!!, selectedTime!!)
                Toast.makeText(this, "Appointment booked successfully", Toast.LENGTH_SHORT).show()
                finish() // Finish after booking to return to the previous screen
            } else {
                Toast.makeText(this, "Doctor is not available at the selected date and time", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please select a date and time", Toast.LENGTH_SHORT).show()
        }
    }
}