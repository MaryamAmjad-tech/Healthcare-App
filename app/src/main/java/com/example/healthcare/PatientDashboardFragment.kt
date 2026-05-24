package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class PatientDashboardFragment : Fragment() {

    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_patient_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireActivity())

        val labTestCard = view.findViewById<CardView>(R.id.cardLabTest)
        labTestCard.setOnClickListener {
            startActivity(Intent(activity, LabTestsActivity::class.java))
        }

        val buyMedicineCard = view.findViewById<CardView>(R.id.cardBuyMedicine)
        buyMedicineCard.setOnClickListener {
            startActivity(Intent(activity, BuyMedicineActivity::class.java))
        }

        val findDoctorCard = view.findViewById<CardView>(R.id.cardFindDoctor)
        findDoctorCard.setOnClickListener {
            startActivity(Intent(activity, FindDoctorActivity::class.java))
        }

        val healthArticlesCard = view.findViewById<CardView>(R.id.cardHealthArticles)
        healthArticlesCard.setOnClickListener {
            startActivity(Intent(activity, HealthArticlesActivity::class.java))
        }

        val orderDetailsCard = view.findViewById<CardView>(R.id.cardOrderDetails)
        orderDetailsCard.setOnClickListener {
            startActivity(Intent(activity, OrderDetailsActivity::class.java))
        }

        val logoutCard = view.findViewById<CardView>(R.id.cardLogout)
        logoutCard.setOnClickListener {
            sessionManager.setLoggedOut()
            val intent = Intent(activity, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }
}
