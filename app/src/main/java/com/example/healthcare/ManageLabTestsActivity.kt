package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ManageLabTestsActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var labTestAdapter: LabTestManagementAdapter
    private val labTestList = ArrayList<LabTest>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manage_lab_tests)

        db = DatabaseHelper(this)

        val labTestsRecyclerView: RecyclerView = findViewById(R.id.recyclerViewLabTests)
        labTestsRecyclerView.layoutManager = LinearLayoutManager(this)
        labTestAdapter = LabTestManagementAdapter(labTestList, { labTest -> editLabTest(labTest) }, { labTest -> deleteLabTest(labTest) })
        labTestsRecyclerView.adapter = labTestAdapter

        val addLabTestButton: Button = findViewById(R.id.buttonAddLabTest)
        addLabTestButton.setOnClickListener {
            startActivity(Intent(this, AddLabTestActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadLabTests()
    }

    private fun loadLabTests() {
        labTestList.clear()
        labTestList.addAll(db.getAllLabTests())
        labTestAdapter.notifyDataSetChanged()
    }

    private fun editLabTest(labTest: LabTest) {
        val intent = Intent(this, AddLabTestActivity::class.java)
        intent.putExtra("lab_test_id", labTest.id)
        startActivity(intent)
    }

    private fun deleteLabTest(labTest: LabTest) {
        db.deleteLabTest(labTest.id)
        loadLabTests()
    }
}
