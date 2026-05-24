package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Locale

class DoctorAppointmentAdapter(
    private val appointmentList: ArrayList<Appointment>,
    private val onApproveClick: (Appointment) -> Unit,
    private val onRejectClick: (Appointment) -> Unit
) : RecyclerView.Adapter<DoctorAppointmentAdapter.AppointmentViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppointmentViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.doctor_appointment_item, parent, false)
        return AppointmentViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: AppointmentViewHolder, position: Int) {
        val currentItem = appointmentList[position]
        holder.patientNameTextView.text = currentItem.patientName
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        holder.appointmentDateTextView.text = dateFormat.format(currentItem.date)
        holder.appointmentTimeTextView.text = currentItem.time
        holder.appointmentStatusTextView.text = currentItem.status
        holder.approveButton.setOnClickListener { onApproveClick(currentItem) }
        holder.rejectButton.setOnClickListener { onRejectClick(currentItem) }
    }

    override fun getItemCount() = appointmentList.size

    class AppointmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val patientNameTextView: TextView = itemView.findViewById(R.id.textViewPatientName)
        val appointmentDateTextView: TextView = itemView.findViewById(R.id.textViewAppointmentDate)
        val appointmentTimeTextView: TextView = itemView.findViewById(R.id.textViewAppointmentTime)
        val appointmentStatusTextView: TextView = itemView.findViewById(R.id.textViewAppointmentStatus)
        val approveButton: Button = itemView.findViewById(R.id.buttonApprove)
        val rejectButton: Button = itemView.findViewById(R.id.buttonReject)
    }
}
