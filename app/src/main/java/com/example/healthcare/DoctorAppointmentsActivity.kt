package com.example.healthcare

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DoctorAppointmentsActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var appointmentAdapter: DoctorAppointmentAdapter
    private val appointmentList = ArrayList<Appointment>()
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_appointments)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        val appointmentsRecyclerView: RecyclerView = findViewById(R.id.recyclerViewAppointments)
        appointmentsRecyclerView.layoutManager = LinearLayoutManager(this)
        appointmentAdapter = DoctorAppointmentAdapter(appointmentList, { appointment -> approveAppointment(appointment) }, { appointment -> rejectAppointment(appointment) })
        appointmentsRecyclerView.adapter = appointmentAdapter

        loadAppointments()
    }

    private fun loadAppointments() {
        appointmentList.clear()
        val doctorUsername = sessionManager.getUsername()
        appointmentList.addAll(db.getAppointmentsForDoctor(doctorUsername))
        appointmentAdapter.notifyDataSetChanged()
    }

    private fun approveAppointment(appointment: Appointment) {
        db.updateAppointmentStatus(appointment.id, "Approved")
        loadAppointments()
    }

    private fun rejectAppointment(appointment: Appointment) {
        db.updateAppointmentStatus(appointment.id, "Rejected")
        loadAppointments()
    }
}
