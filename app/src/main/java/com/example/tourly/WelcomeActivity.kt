package com.example.tourly

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)
        
        // Initialize button click listeners
        setupButtonListeners()
    }
    
    private fun setupButtonListeners() {
        findViewById<android.widget.Button>(R.id.loginButton).setOnClickListener {
            // Navigate to LoginActivity (detailed login screen)
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
        
        findViewById<android.widget.Button>(R.id.signUpButton).setOnClickListener {
            // Navigate to SignUpActivity
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
    }
}