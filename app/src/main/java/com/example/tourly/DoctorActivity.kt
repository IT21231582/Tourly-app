package com.example.tourly

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class DoctorActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor)
        
        // Set action bar title
        supportActionBar?.title = getString(R.string.title_doctor)
    }
}

