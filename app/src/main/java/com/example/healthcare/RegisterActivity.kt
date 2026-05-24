package com.example.healthcare

import android.content.ContentValues
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        db = DatabaseHelper(this)

        val usernameEditText = findViewById<EditText>(R.id.editTextUsername)
        val emailEditText = findViewById<EditText>(R.id.editTextEmail)
        val passwordEditText = findViewById<EditText>(R.id.editTextPassword)
        val roleRadioGroup = findViewById<RadioGroup>(R.id.radioGroupRole)
        val doctorDetailsLayout = findViewById<LinearLayout>(R.id.doctorDetailsLayout)
        val specialitySpinner = findViewById<Spinner>(R.id.spinnerSpeciality)
        val hospitalEditText = findViewById<EditText>(R.id.editTextHospital)
        val experienceEditText = findViewById<EditText>(R.id.editTextExperience)
        val phoneEditText = findViewById<EditText>(R.id.editTextPhone)
        val feesEditText = findViewById<EditText>(R.id.editTextFees)
        val registerButton = findViewById<Button>(R.id.buttonRegister)
        val loginTextView = findViewById<TextView>(R.id.textViewLogin)

        // Populate speciality spinner
        val specialities = arrayOf("Cardiologist", "Dermatologist", "Family Physician", "Dentist", "Dietitian")
        val specialityAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, specialities)
        specialityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        specialitySpinner.adapter = specialityAdapter

        roleRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.radioButtonDoctor) {
                doctorDetailsLayout.visibility = View.VISIBLE
            } else {
                doctorDetailsLayout.visibility = View.GONE
            }
        }

        registerButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()
            val selectedRadioButtonId = roleRadioGroup.checkedRadioButtonId

            if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && selectedRadioButtonId != -1) {
                val roleRadioButton = findViewById<RadioButton>(selectedRadioButtonId)
                val role = roleRadioButton.text.toString().replace("I am a ", "")

                val result = db.addUser(username, email, password, role)
                
                if (result != -1L) {
                    if (role == "Doctor") {
                        val speciality = specialitySpinner.selectedItem.toString()
                        val hospital = hospitalEditText.text.toString()
                        val experience = experienceEditText.text.toString()
                        val phone = phoneEditText.text.toString()
                        val fees = feesEditText.text.toString()
                        db.addDoctor(username, username, speciality, hospital, experience, phone, fees, "Mon-Fri")
                    }
                    Toast.makeText(this, "Registration successful", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Registration failed", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }

        loginTextView.setOnClickListener {
            finish()
        }
    }
}
