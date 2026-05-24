package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class FindDoctorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_find_doctor)

        val familyPhysician: CardView = findViewById(R.id.cardFDFamilyPhysician)
        familyPhysician.setOnClickListener {
            val intent = Intent(this, DoctorListActivity::class.java)
            intent.putExtra("SPECIALITY", "Family Physician")
            startActivity(intent)
        }

        val dietician: CardView = findViewById(R.id.cardFDDietician)
        dietician.setOnClickListener {
            val intent = Intent(this, DoctorListActivity::class.java)
            intent.putExtra("SPECIALITY", "Dietician")
            startActivity(intent)
        }

        val dentist: CardView = findViewById(R.id.cardFDDentist)
        dentist.setOnClickListener {
            val intent = Intent(this, DoctorListActivity::class.java)
            intent.putExtra("SPECIALITY", "Dentist")
            startActivity(intent)
        }

        val surgeon: CardView = findViewById(R.id.cardFDSurgeon)
        surgeon.setOnClickListener {
            val intent = Intent(this, DoctorListActivity::class.java)
            intent.putExtra("SPECIALITY", "Surgeon")
            startActivity(intent)
        }

        val cardiologists: CardView = findViewById(R.id.cardFDCardiologists)
        cardiologists.setOnClickListener {
            val intent = Intent(this, DoctorListActivity::class.java)
            intent.putExtra("SPECIALITY", "Cardiologist")
            startActivity(intent)
        }

        val back: CardView = findViewById(R.id.cardFDBack)
        back.setOnClickListener {
            finish()
        }
    }
}
