package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OrderAdapter(private val orderList: ArrayList<Order>, private val onDeleteClick: (Order) -> Unit) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.order_item, parent, false)
        return OrderViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val currentItem = orderList[position]
        holder.medicineNameTextView.text = currentItem.medicineName
        holder.quantityTextView.text = "Quantity: ${currentItem.quantity}"
        holder.priceTextView.text = "Price: $${currentItem.price}"
        holder.deleteButton.setOnClickListener { onDeleteClick(currentItem) }
    }

    override fun getItemCount() = orderList.size

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val medicineNameTextView: TextView = itemView.findViewById(R.id.textViewOrderMedicineName)
        val quantityTextView: TextView = itemView.findViewById(R.id.textViewOrderQuantity)
        val priceTextView: TextView = itemView.findViewById(R.id.textViewOrderPrice)
        val deleteButton: Button = itemView.findViewById(R.id.buttonDeleteOrder)
    }
}
