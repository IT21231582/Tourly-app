package com.example.tourly

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MessagesActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messages)
        
        // Set action bar title
        supportActionBar?.title = getString(R.string.title_messages)
    }
}

