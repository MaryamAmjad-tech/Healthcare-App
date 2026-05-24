package com.example.healthcare

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BuyMedicineActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var medicineAdapter: MedicineAdapter
    private val medicineList = ArrayList<Medicine>()
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buy_medicine)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewMedicines)
        recyclerView.layoutManager = LinearLayoutManager(this)
        medicineAdapter = MedicineAdapter(medicineList) { medicine ->
            val username = sessionManager.getUsername()
            db.addOrder(username, medicine.name, 1, medicine.price)
            Toast.makeText(this, "Added to cart: ${medicine.name}", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = medicineAdapter

        loadMedicines()
    }

    private fun loadMedicines() {
        medicineList.clear()
        medicineList.addAll(db.getAllMedicines())
        medicineAdapter.notifyDataSetChanged()
    }
}
