package com.example.healthcare

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var sessionManager: SessionManager
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        val usernameEditText: EditText = findViewById(R.id.editTextProfileUsername)
        val emailEditText: EditText = findViewById(R.id.editTextProfileEmail)
        val passwordEditText: EditText = findViewById(R.id.editTextProfilePassword)
        val updateButton: Button = findViewById(R.id.buttonSaveProfile)

        val username = sessionManager.getUsername()
        val user = db.getUser(username)

        if (user != null) {
            userId = user.id
            usernameEditText.setText(user.username)
            emailEditText.setText(user.email)
            passwordEditText.setText(user.password)
        }

        updateButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                db.updateUser(userId, email, password)
                Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
