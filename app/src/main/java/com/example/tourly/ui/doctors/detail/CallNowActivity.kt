package com.example.tourly.ui.doctors.detail

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R

class CallNowActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_call_now)

        val img = findViewById<ImageView>(R.id.imgCallMock)
        val resId = intent.getIntExtra("mock", R.drawable.call_ui) // default to call_ui
        img.setImageResource(resId)

        // Optional: tap to close prototype screen
        img.setOnClickListener { finish() }
    }
}