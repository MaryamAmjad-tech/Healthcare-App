package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LabTestManagementAdapter(
    private val labTestList: ArrayList<LabTest>,
    private val onEditClick: (LabTest) -> Unit,
    private val onDeleteClick: (LabTest) -> Unit
) : RecyclerView.Adapter<LabTestManagementAdapter.LabTestViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LabTestViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.lab_test_management_item, parent, false)
        return LabTestViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: LabTestViewHolder, position: Int) {
        val currentItem = labTestList[position]
        holder.labTestNameTextView.text = currentItem.name
        holder.labTestDescriptionTextView.text = currentItem.description
        holder.labTestPriceTextView.text = "Price: $${currentItem.price}"
        holder.editButton.setOnClickListener { onEditClick(currentItem) }
        holder.deleteButton.setOnClickListener { onDeleteClick(currentItem) }
    }

    override fun getItemCount() = labTestList.size

    class LabTestViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val labTestNameTextView: TextView = itemView.findViewById(R.id.textViewLabTestName)
        val labTestDescriptionTextView: TextView = itemView.findViewById(R.id.textViewLabTestDescription)
        val labTestPriceTextView: TextView = itemView.findViewById(R.id.textViewLabTestPrice)
        val editButton: Button = itemView.findViewById(R.id.buttonEditLabTest)
        val deleteButton: Button = itemView.findViewById(R.id.buttonDeleteLabTest)
    }
}
