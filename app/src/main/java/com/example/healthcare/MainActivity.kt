package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sessionManager = SessionManager(this)

        // 🔐 Check login state
        if (!sessionManager.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        val role = sessionManager.getRole()

        val fragment = when (role) {
            "Patient" -> PatientDashboardFragment()
            "Doctor" -> DoctorDashboardFragment()
            "admin" -> AdminDashboardFragment()
            else -> PatientDashboardFragment() // safety fallback
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

}

