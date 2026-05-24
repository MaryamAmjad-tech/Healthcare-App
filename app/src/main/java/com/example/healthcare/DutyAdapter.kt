package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Locale

class DutyAdapter(
    private val dutyList: ArrayList<Duty>,
    private val onUpdateClick: (Duty) -> Unit,
    private val onDeleteClick: (Duty) -> Unit
) : RecyclerView.Adapter<DutyAdapter.DutyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DutyViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.duty_item, parent, false)
        return DutyViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: DutyViewHolder, position: Int) {
        val currentItem = dutyList[position]
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        holder.dutyDateTextView.text = dateFormat.format(currentItem.date)
        holder.dutyShiftTextView.text = currentItem.shift
        holder.dutyStatusTextView.text = currentItem.status
        holder.updateButton.setOnClickListener { onUpdateClick(currentItem) }
        holder.deleteButton.setOnClickListener { onDeleteClick(currentItem) }
    }

    override fun getItemCount() = dutyList.size

    class DutyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dutyDateTextView: TextView = itemView.findViewById(R.id.textViewDutyDate)
        val dutyShiftTextView: TextView = itemView.findViewById(R.id.textViewDutyShift)
        val dutyStatusTextView: TextView = itemView.findViewById(R.id.textViewDutyStatus)
        val updateButton: Button = itemView.findViewById(R.id.buttonUpdateDuty)
        val deleteButton: Button = itemView.findViewById(R.id.buttonDeleteDuty)
    }
}
