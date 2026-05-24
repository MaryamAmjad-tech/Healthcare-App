package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DoctorAdapter(
    private val doctorList: ArrayList<Doctor>,
    private val onBookAppointmentClick: (Doctor) -> Unit
) : RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoctorViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.doctor_item, parent, false)
        return DoctorViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: DoctorViewHolder, position: Int) {
        val currentItem = doctorList[position]
        holder.nameTextView.text = currentItem.name
        holder.specialityTextView.text = currentItem.speciality
        holder.hospitalTextView.text = currentItem.hospital
        holder.experienceTextView.text = currentItem.experience
        holder.phoneTextView.text = currentItem.phone
        holder.feesTextView.text = currentItem.fees
        holder.availabilityTextView.text = currentItem.availability

        holder.bookAppointmentButton.setOnClickListener {
            onBookAppointmentClick(currentItem)
        }
    }

    override fun getItemCount() = doctorList.size

    class DoctorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.textViewDoctorName)
        val specialityTextView: TextView = itemView.findViewById(R.id.textViewDoctorSpeciality)
        val hospitalTextView: TextView = itemView.findViewById(R.id.textViewDoctorHospital)
        val experienceTextView: TextView = itemView.findViewById(R.id.textViewDoctorExperience)
        val phoneTextView: TextView = itemView.findViewById(R.id.textViewDoctorPhone)
        val feesTextView: TextView = itemView.findViewById(R.id.textViewDoctorFees)
        val availabilityTextView: TextView = itemView.findViewById(R.id.textViewDoctorAvailability)
        val bookAppointmentButton: Button = itemView.findViewById(R.id.buttonBookAppointment)
    }
}
