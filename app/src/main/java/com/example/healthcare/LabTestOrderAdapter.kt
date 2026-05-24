package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LabTestOrderAdapter(private val labTestOrderList: ArrayList<LabTestOrder>, private val onDeleteClick: (LabTestOrder) -> Unit) : RecyclerView.Adapter<LabTestOrderAdapter.LabTestOrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LabTestOrderViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.lab_test_order_item, parent, false)
        return LabTestOrderViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: LabTestOrderViewHolder, position: Int) {
        val currentItem = labTestOrderList[position]
        holder.labTestNameTextView.text = currentItem.labTestName
        holder.labTestDateTextView.text = currentItem.date
        holder.labTestTimeTextView.text = currentItem.time
        holder.labTestPriceTextView.text = "Price: $${currentItem.price}"
        holder.deleteButton.setOnClickListener { onDeleteClick(currentItem) }
    }

    override fun getItemCount() = labTestOrderList.size

    class LabTestOrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val labTestNameTextView: TextView = itemView.findViewById(R.id.textViewLabTestOrderName)
        val labTestDateTextView: TextView = itemView.findViewById(R.id.textViewLabTestOrderDate)
        val labTestTimeTextView: TextView = itemView.findViewById(R.id.textViewLabTestOrderTime)
        val labTestPriceTextView: TextView = itemView.findViewById(R.id.textViewLabTestOrderPrice)
        val deleteButton: Button = itemView.findViewById(R.id.buttonDeleteLabTestOrder)
    }
}
