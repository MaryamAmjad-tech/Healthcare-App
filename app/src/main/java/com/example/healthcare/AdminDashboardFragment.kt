package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class AdminDashboardFragment : Fragment() {

    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_admin_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())

        val manageUsersButton = view.findViewById<Button>(R.id.btnManageUsers)
        manageUsersButton.setOnClickListener {
            startActivity(Intent(activity, UserManagementActivity::class.java))
        }

        val manageLabTestsButton = view.findViewById<Button>(R.id.btnManageLabTests)
        manageLabTestsButton.setOnClickListener {
            startActivity(Intent(activity, ManageLabTestsActivity::class.java))
        }

        val profileButton = view.findViewById<Button>(R.id.btnProfile)
        profileButton.setOnClickListener {
            val intent = Intent(activity, ProfileActivity::class.java)
            intent.putExtra("USERNAME", sessionManager.getUsername())
            startActivity(intent)
        }

        val logoutButton = view.findViewById<Button>(R.id.btnLogout)
        logoutButton.setOnClickListener {
            sessionManager.setLoggedOut()
            val intent = Intent(activity, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }
}
