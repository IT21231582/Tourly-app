package com.example.tourly

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SetPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_set_password)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        // Create New Password Button
        findViewById<android.widget.Button>(R.id.createPasswordButton).setOnClickListener {
            val password = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.passwordEditText).text.toString()
            val confirmPassword = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.confirmPasswordEditText).text.toString()
            
            if (password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            // TODO: Implement actual password reset logic
            Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_SHORT).show()
            
            // Navigate back to login screen
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}

