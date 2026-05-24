package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ManageDutyActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var dutyAdapter: DutyAdapter
    private val dutyList = ArrayList<Duty>()
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manage_duty)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        val dutyRecyclerView: RecyclerView = findViewById(R.id.recyclerViewDutySlots)
        dutyRecyclerView.layoutManager = LinearLayoutManager(this)
        dutyAdapter = DutyAdapter(dutyList, { duty -> editDuty(duty) }, { duty -> deleteDuty(duty) })
        dutyRecyclerView.adapter = dutyAdapter

        val addDutySlotButton: Button = findViewById(R.id.buttonAddDutySlot)
        addDutySlotButton.setOnClickListener {
            startActivity(Intent(this, AddDutyActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadDuties()
    }

    private fun loadDuties() {
        dutyList.clear()
        val doctorUsername = sessionManager.getUsername()
        dutyList.addAll(db.getDutiesForDoctor(doctorUsername))
        dutyAdapter.notifyDataSetChanged()
    }

    private fun editDuty(duty: Duty) {
        val intent = Intent(this, AddDutyActivity::class.java)
        intent.putExtra("duty_id", duty.id)
        startActivity(intent)
    }

    private fun deleteDuty(duty: Duty) {
        db.deleteDuty(duty.id)
        loadDuties()
    }
}
