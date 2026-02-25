package com.example.collegelogin

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<EditText>(R.id.et_email)
        val etPassword = findViewById<EditText>(R.id.et_password)
        val btnValidate = findViewById<Button>(R.id.btn_validate)

        btnValidate.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // i) Check empty fields
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Both fields should not be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) Validate college email (example: must end with rajalakshmi.edu.in)
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() ||
                !email.endsWith("@rajalakshmi.edu.in")) {

                Toast.makeText(this, "Enter a valid college email ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // iii) Password validation
            val passwordPattern =
                Regex("^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#\$%^&+=!]).{12,}$")

            if (!passwordPattern.containsMatchIn(password)) {
                Toast.makeText(
                    this,
                    "Password must contain 12 characters, 1 uppercase, 1 number & 1 special symbol",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}