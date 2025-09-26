package com.example.tourly

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        // Log In Button
        findViewById<android.widget.Button>(R.id.loginButton).setOnClickListener {
            // TODO: Implement actual login logic
            Toast.makeText(this, "Login functionality coming soon!", Toast.LENGTH_SHORT).show()
            // For now, go back to welcome screen
            finish()
        }
        
        // Forgot Password
        findViewById<android.widget.TextView>(R.id.forgotPasswordText).setOnClickListener {
            val intent = Intent(this, SetPasswordActivity::class.java)
            startActivity(intent)
        }
        
        // Social Login Buttons
        findViewById<android.widget.Button>(R.id.googleButton).setOnClickListener {
            Toast.makeText(this, "Google login coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        findViewById<android.widget.Button>(R.id.facebookButton).setOnClickListener {
            Toast.makeText(this, "Facebook login coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        // Sign Up Text
        findViewById<android.widget.TextView>(R.id.signUpText).setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
    }
}