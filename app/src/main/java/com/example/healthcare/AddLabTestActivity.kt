package com.example.healthcare

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddLabTestActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private var labTestId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_lab_test)

        db = DatabaseHelper(this)

        val labTestNameEditText: EditText = findViewById(R.id.editTextLabTestName)
        val labTestDescriptionEditText: EditText = findViewById(R.id.editTextLabTestDescription)
        val labTestPriceEditText: EditText = findViewById(R.id.editTextLabTestPrice)
        val saveButton: Button = findViewById(R.id.buttonSaveLabTest)

        labTestId = intent.getIntExtra("lab_test_id", -1)

        if (labTestId != -1) {
            val labTest = db.getAllLabTests().find { it.id == labTestId }
            if (labTest != null) {
                labTestNameEditText.setText(labTest.name)
                labTestDescriptionEditText.setText(labTest.description)
                labTestPriceEditText.setText(labTest.price.toString())
            }
        }

        saveButton.setOnClickListener {
            val name = labTestNameEditText.text.toString()
            val description = labTestDescriptionEditText.text.toString()
            val price = labTestPriceEditText.text.toString().toDoubleOrNull()

            if (name.isNotEmpty() && description.isNotEmpty() && price != null) {
                if (labTestId == -1) {
                    db.addLabTest(name, description, price)
                    Toast.makeText(this, "Lab test added successfully", Toast.LENGTH_SHORT).show()
                } else {
                    db.updateLabTest(labTestId, name, description, price)
                    Toast.makeText(this, "Lab test updated successfully", Toast.LENGTH_SHORT).show()
                }
                finish()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
