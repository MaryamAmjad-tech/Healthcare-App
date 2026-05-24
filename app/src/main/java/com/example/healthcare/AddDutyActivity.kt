package com.example.healthcare

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class AddDutyActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var sessionManager: SessionManager
    private var dutyId: Int = -1
    private lateinit var dateTextView: TextView
    private lateinit var shiftSpinner: Spinner
    private lateinit var statusSpinner: Spinner
    private var selectedDate: Date? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_duty)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        dateTextView = findViewById(R.id.textViewDutyDate)
        shiftSpinner = findViewById(R.id.spinnerDutyShift)
        statusSpinner = findViewById(R.id.spinnerDutyStatus)
        val saveButton: Button = findViewById(R.id.buttonSaveDuty)

        dutyId = intent.getIntExtra("duty_id", -1)

        // Setup Spinners
        val shiftAdapter = ArrayAdapter.createFromResource(this, R.array.shift_options, android.R.layout.simple_spinner_item)
        shiftAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        shiftSpinner.adapter = shiftAdapter

        val statusAdapter = ArrayAdapter.createFromResource(this, R.array.status_options, android.R.layout.simple_spinner_item)
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        statusSpinner.adapter = statusAdapter

        if (dutyId != -1) {
            val duty = db.getDutiesForDoctor(sessionManager.getUsername()).find { it.id == dutyId }
            if (duty != null) {
                val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                dateTextView.text = dateFormat.format(duty.date)
                selectedDate = duty.date

                val shiftPosition = (shiftSpinner.adapter as ArrayAdapter<String>).getPosition(duty.shift)
                shiftSpinner.setSelection(shiftPosition)

                val statusPosition = (statusSpinner.adapter as ArrayAdapter<String>).getPosition(duty.status)
                statusSpinner.setSelection(statusPosition)
            }
        }

        dateTextView.setOnClickListener {
            showDatePicker()
        }

        saveButton.setOnClickListener {
            val shift = shiftSpinner.selectedItem.toString()
            val status = statusSpinner.selectedItem.toString()

            if (selectedDate != null) {
                if (dutyId == -1) {
                    db.addDuty(sessionManager.getUsername(), selectedDate!!, shift, status)
                    Toast.makeText(this, "Duty slot added successfully", Toast.LENGTH_SHORT).show()
                } else {
                    db.updateDuty(dutyId, selectedDate!!, shift, status)
                    Toast.makeText(this, "Duty slot updated successfully", Toast.LENGTH_SHORT).show()
                }
                finish()
            } else {
                Toast.makeText(this, "Please select a date", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            val selectedCalendar = Calendar.getInstance()
            selectedCalendar.set(selectedYear, selectedMonth, selectedDay)
            selectedDate = selectedCalendar.time
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            dateTextView.text = dateFormat.format(selectedDate!!)
        }, year, month, day)

        datePickerDialog.show()
    }
}