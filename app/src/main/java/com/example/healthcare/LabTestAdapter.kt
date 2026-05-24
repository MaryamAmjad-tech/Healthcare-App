package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LabTestAdapter(
    private val labTestList: ArrayList<LabTest>,
    private val onItemClick: (LabTest) -> Unit
) : RecyclerView.Adapter<LabTestAdapter.LabTestViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LabTestViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.lab_test_item, parent, false)
        return LabTestViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: LabTestViewHolder, position: Int) {
        val currentItem = labTestList[position]
        holder.packageNameTextView.text = "Package ${position + 1} : ${currentItem.name}"
        holder.totalCostTextView.text = "Total Cost : ${currentItem.price}/-"
        holder.itemView.setOnClickListener {
            onItemClick(currentItem)
        }
    }

    override fun getItemCount() = labTestList.size

    class LabTestViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val packageNameTextView: TextView = itemView.findViewById(R.id.textViewPackageName)
        val totalCostTextView: TextView = itemView.findViewById(R.id.textViewTotalCost)
    }
}
