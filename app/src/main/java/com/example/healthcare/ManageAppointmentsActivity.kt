package com.example.healthcare

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ManageAppointmentsActivity : AppCompatActivity() {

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
        createNotificationChannel()
    }

    private fun loadAppointments() {
        appointmentList.clear()
        val doctorUsername = sessionManager.getUsername()
        appointmentList.addAll(db.getAppointmentsForDoctor(doctorUsername))
        appointmentAdapter.notifyDataSetChanged()
    }

    private fun approveAppointment(appointment: Appointment) {
        db.updateAppointmentStatus(appointment.id, "Approved")
        sendNotification(appointment.patientName, "Your appointment with ${appointment.doctorName} has been approved.")
        loadAppointments()
    }

    private fun rejectAppointment(appointment: Appointment) {
        db.updateAppointmentStatus(appointment.id, "Rejected")
        sendNotification(appointment.patientName, "Your appointment with ${appointment.doctorName} has been rejected.")
        loadAppointments()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Appointment Status"
            val descriptionText = "Notifications for appointment status changes"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel("APPOINTMENT_STATUS", name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun sendNotification(patientName: String, message: String) {
        val notificationId = 1
        val builder = NotificationCompat.Builder(this, "APPOINTMENT_STATUS")
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Appointment Status")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        val notificationManager: NotificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(notificationId, builder.build())
    }
}
