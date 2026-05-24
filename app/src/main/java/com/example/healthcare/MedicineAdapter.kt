package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MedicineAdapter(
    private val medicineList: ArrayList<Medicine>,
    private val onAddToCartClick: (Medicine) -> Unit
) : RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicineViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.medicine_item, parent, false)
        return MedicineViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: MedicineViewHolder, position: Int) {
        val currentItem = medicineList[position]
        holder.nameTextView.text = currentItem.name
        holder.descriptionTextView.text = currentItem.description
        holder.priceTextView.text = "$${currentItem.price}"
        holder.addToCartButton.setOnClickListener {
            onAddToCartClick(currentItem)
        }
    }

    override fun getItemCount() = medicineList.size

    class MedicineViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.textViewMedicineName)
        val descriptionTextView: TextView = itemView.findViewById(R.id.textViewMedicineDescription)
        val priceTextView: TextView = itemView.findViewById(R.id.textViewMedicinePrice)
        val addToCartButton: Button = itemView.findViewById(R.id.buttonAddToCart)
    }
}
