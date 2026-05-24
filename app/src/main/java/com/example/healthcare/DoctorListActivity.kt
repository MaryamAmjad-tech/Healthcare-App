package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DoctorListActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var doctorAdapter: DoctorAdapter
    private val doctorList = ArrayList<Doctor>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_list)

        db = DatabaseHelper(this)

        val titleTextView: TextView = findViewById(R.id.textViewDoctorListTitle)
        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewDoctorList)

        val speciality = intent.getStringExtra("SPECIALITY") ?: ""
        titleTextView.text = speciality

        recyclerView.layoutManager = LinearLayoutManager(this)
        doctorAdapter = DoctorAdapter(doctorList) { doctor ->
            val intent = Intent(this, BookAppointmentActivity::class.java)
            intent.putExtra("DOCTOR_USERNAME", doctor.username)
            startActivity(intent)
        }
        recyclerView.adapter = doctorAdapter

        loadDoctors(speciality)
    }

    private fun loadDoctors(speciality: String) {
        doctorList.clear()
        doctorList.addAll(db.getDoctorsBySpeciality(speciality))
        doctorAdapter.notifyDataSetChanged()
    }
}
