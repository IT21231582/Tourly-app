package com.example.tourly.ui.doctors.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R

class CallNowActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(android.R.layout.simple_list_item_1) // empty UI placeholder
        title = "Calling…"
    }
}
