package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class UserManagementActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var userAdapter: UserAdapter
    private val userList = ArrayList<User>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_management)

        db = DatabaseHelper(this)

        val usersRecyclerView: RecyclerView = findViewById(R.id.recyclerViewUsers)
        usersRecyclerView.layoutManager = LinearLayoutManager(this)
        userAdapter = UserAdapter(userList)
        usersRecyclerView.adapter = userAdapter

        val addUserButton: Button = findViewById(R.id.buttonAddUser)
        addUserButton.setOnClickListener {
            startActivity(Intent(this, AddUserActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadUsers()
    }

    private fun loadUsers() {
        userList.clear()
        userList.addAll(db.getAllUsers())
        userAdapter.notifyDataSetChanged()
    }
}
