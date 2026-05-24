package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Locale

class AppointmentAdapter(
    private val appointmentList: List<Appointment>,
    private val onApproveClick: (Appointment) -> Unit,
    private val onRejectClick: (Appointment) -> Unit
) : RecyclerView.Adapter<AppointmentAdapter.AppointmentViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppointmentViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_appointment, parent, false)
        return AppointmentViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: AppointmentViewHolder, position: Int) {
        val currentItem = appointmentList[position]
        holder.patientNameTextView.text = currentItem.patientName
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        holder.dateTextView.text = dateFormat.format(currentItem.date)
        holder.timeTextView.text = currentItem.time
        holder.statusTextView.text = currentItem.status

        holder.approveButton.setOnClickListener {
            onApproveClick(currentItem)
        }

        holder.rejectButton.setOnClickListener {
            onRejectClick(currentItem)
        }
    }

    override fun getItemCount() = appointmentList.size

    class AppointmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val patientNameTextView: TextView = itemView.findViewById(R.id.textViewPatientName)
        val dateTextView: TextView = itemView.findViewById(R.id.textViewAppointmentDate)
        val timeTextView: TextView = itemView.findViewById(R.id.textViewAppointmentTime)
        val statusTextView: TextView = itemView.findViewById(R.id.textViewAppointmentStatus)
        val approveButton: Button = itemView.findViewById(R.id.buttonApprove)
        val rejectButton: Button = itemView.findViewById(R.id.buttonReject)
    }
}
