package com.example.tourly

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class SosActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sos)
        
        // Set action bar title
        supportActionBar?.title = getString(R.string.title_sos)
    }
}

