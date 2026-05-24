package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class OrderDetailsActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var orderAdapter: OrderAdapter
    private val orderList = ArrayList<Order>()
    private lateinit var labTestOrderAdapter: LabTestOrderAdapter
    private val labTestOrderList = ArrayList<LabTestOrder>()
    private lateinit var sessionManager: SessionManager
    private lateinit var totalTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_details)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        totalTextView = findViewById(R.id.textViewTotal)

        val medicineOrdersRecyclerView: RecyclerView = findViewById(R.id.recyclerViewOrders)
        medicineOrdersRecyclerView.layoutManager = LinearLayoutManager(this)
        orderAdapter = OrderAdapter(orderList) { order -> deleteOrder(order) }
        medicineOrdersRecyclerView.adapter = orderAdapter

        val labTestOrdersRecyclerView: RecyclerView = findViewById(R.id.recyclerViewLabTestOrders)
        labTestOrdersRecyclerView.layoutManager = LinearLayoutManager(this)
        labTestOrderAdapter = LabTestOrderAdapter(labTestOrderList) { labTestOrder -> deleteLabTestOrder(labTestOrder) }
        labTestOrdersRecyclerView.adapter = labTestOrderAdapter

        val username = sessionManager.getUsername()
        loadOrders(username)
        loadLabTestOrders(username)

        val checkoutButton: Button = findViewById(R.id.buttonCheckout)
        checkoutButton.setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)
            intent.putExtra("total", calculateTotal())
            startActivity(intent)
        }

        val goBackButton: Button = findViewById(R.id.buttonGoBack)
        goBackButton.setOnClickListener {
            finish()
        }
    }

    private fun loadOrders(username: String) {
        orderList.clear()
        orderList.addAll(db.getOrdersForUser(username))
        orderAdapter.notifyDataSetChanged()
        calculateTotal()
    }

    private fun loadLabTestOrders(username: String) {
        labTestOrderList.clear()
        labTestOrderList.addAll(db.getLabTestOrdersForUser(username))
        labTestOrderAdapter.notifyDataSetChanged()
        calculateTotal()
    }

    private fun deleteOrder(order: Order) {
        db.deleteOrder(order.id)
        loadOrders(sessionManager.getUsername())
    }

    private fun deleteLabTestOrder(labTestOrder: LabTestOrder) {
        db.deleteLabTestOrder(labTestOrder.id)
        loadLabTestOrders(sessionManager.getUsername())
    }

    private fun calculateTotal(): Double {
        var total = 0.0
        for (order in orderList) {
            total += order.price * order.quantity
        }
        for (labTestOrder in labTestOrderList) {
            total += labTestOrder.price
        }
        totalTextView.text = String.format("Total: $%.2f", total)
        return total
    }
}
