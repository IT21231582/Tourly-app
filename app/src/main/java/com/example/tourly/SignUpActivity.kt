package com.example.tourly

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        // Sign Up Button
        findViewById<android.widget.Button>(R.id.signUpButton).setOnClickListener {
            // TODO: Implement actual sign up logic
            Toast.makeText(this, "Sign up functionality coming soon!", Toast.LENGTH_SHORT).show()
            // For now, navigate to home screen
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
        
        // Social Sign Up Buttons
        findViewById<android.widget.Button>(R.id.googleButton).setOnClickListener {
            Toast.makeText(this, "Google sign up coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        findViewById<android.widget.Button>(R.id.facebookButton).setOnClickListener {
            Toast.makeText(this, "Facebook sign up coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        // Log In Text
        findViewById<android.widget.TextView>(R.id.logInText).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}
