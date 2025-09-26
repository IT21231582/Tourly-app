package com.example.tourly

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class HospitalActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hospital)
        
        // Set action bar title
        supportActionBar?.title = "Hospital"
    }
}
