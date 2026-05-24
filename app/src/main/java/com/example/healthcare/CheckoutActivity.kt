package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        db = DatabaseHelper(this)
        sessionManager = SessionManager(this)

        val total = intent.getDoubleExtra("total", 0.0)
        val totalTextView: TextView = findViewById(R.id.textViewCheckoutTotal)
        totalTextView.text = String.format("Total: $%.2f", total)

        val confirmOrderButton: Button = findViewById(R.id.buttonConfirmOrder)
        confirmOrderButton.setOnClickListener {
            val username = sessionManager.getUsername()
            db.clearCart(username)
            Toast.makeText(this, "Order confirmed!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        val cancelCheckoutButton: Button = findViewById(R.id.buttonCancelCheckout)
        cancelCheckoutButton.setOnClickListener {
            finish()
        }
    }
}
