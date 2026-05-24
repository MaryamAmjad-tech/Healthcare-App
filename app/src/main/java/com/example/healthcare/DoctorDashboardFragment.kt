package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class DoctorDashboardFragment : Fragment() {

    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_doctor_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())

        val viewAppointmentsButton = view.findViewById<Button>(R.id.btnViewAppointments)
        viewAppointmentsButton.setOnClickListener {
            val intent = Intent(activity, ManageAppointmentsActivity::class.java)
            intent.putExtra("USERNAME", sessionManager.getUsername())
            startActivity(intent)
        }

        val manageDutyButton = view.findViewById<Button>(R.id.btnManageDuty)
        manageDutyButton.setOnClickListener {
            val intent = Intent(activity, ManageDutyActivity::class.java)
            intent.putExtra("USERNAME", sessionManager.getUsername())
            startActivity(intent)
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
