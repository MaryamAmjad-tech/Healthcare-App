package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LabTestsActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var labTestAdapter: LabTestAdapter
    private val labTestList = ArrayList<LabTest>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lab_tests)

        db = DatabaseHelper(this)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewLabTests)
        recyclerView.layoutManager = LinearLayoutManager(this)
        labTestAdapter = LabTestAdapter(labTestList) { labTest ->
            val intent = Intent(this, LabTestDetailsActivity::class.java)
            intent.putExtra("LAB_TEST_NAME", labTest.name)
            intent.putExtra("LAB_TEST_PRICE", labTest.price)
            startActivity(intent)
        }
        recyclerView.adapter = labTestAdapter

        loadLabTests()
    }

    private fun loadLabTests() {
        labTestList.clear()
        labTestList.addAll(db.getAllLabTests())
        labTestAdapter.notifyDataSetChanged()
    }
}
