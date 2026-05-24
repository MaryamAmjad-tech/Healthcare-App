package com.example.healthcare

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ViewAppointmentsActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var appointmentAdapter: AppointmentAdapter
    private val appointmentList = ArrayList<Appointment>()

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // Permission is granted. Continue the action or workflow in your
            // app.
        } else {
            // Explain to the user that the feature is unavailable because the
            // features requires a permission that the user has denied. At the
            // same time, respect the user's decision. Don't link to system
            // settings in an effort to convince the user to change their
            // decision.
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_appointments)

        db = DatabaseHelper(this)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewAppointments)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val username = intent.getStringExtra("USERNAME") ?: ""

        appointmentAdapter = AppointmentAdapter(appointmentList,
            { appointment ->
                db.updateAppointmentStatus(appointment.id, "Approved")
                sendNotification("Appointment Approved", "Your appointment with ${appointment.doctorName} has been approved.")
                loadAppointments(username)
            },
            { appointment ->
                db.updateAppointmentStatus(appointment.id, "Rejected")
                sendNotification("Appointment Rejected", "Your appointment with ${appointment.doctorName} has been rejected.")
                loadAppointments(username)
            }
        )

        recyclerView.adapter = appointmentAdapter

        loadAppointments(username)
    }

    private fun loadAppointments(username: String) {
        appointmentList.clear()
        appointmentList.addAll(db.getAppointmentsForDoctor(username))
        appointmentAdapter.notifyDataSetChanged()
    }

    private fun sendNotification(title: String, message: String) {
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel("default", "Default", NotificationManager.IMPORTANCE_DEFAULT)
            notificationManager.createNotificationChannel(channel)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
                PackageManager.PERMISSION_GRANTED
            ) {
                val builder = NotificationCompat.Builder(this, "default")
                    .setContentTitle(title)
                    .setContentText(message)
                    .setSmallIcon(R.drawable.ic_notification)

                notificationManager.notify(1, builder.build())
            } else {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            val builder = NotificationCompat.Builder(this, "default")
                .setContentTitle(title)
                .setContentText(message)
                .setSmallIcon(R.drawable.ic_notification)

            notificationManager.notify(1, builder.build())
        }
    }
}
