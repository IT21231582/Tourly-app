package com.example.tourly

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.ui.doctors.DoctorsActivity
import com.example.tourly.ui.hospitals.HospitalsActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val ac = findViewById<AutoCompleteTextView?>(R.id.acLocationSearch)
        ac?.setAdapter(ArrayAdapter(this, android.R.layout.simple_list_item_1, listOf("Galle","Unawatuna","Mirissa")))
        findViewById<View?>(R.id.btnDoctor)?.setOnClickListener {
            startActivity(Intent(this, DoctorsActivity::class.java))
        }
        findViewById<View?>(R.id.btnSos)?.setOnClickListener {
            startActivity(Intent(this, com.example.tourly.ui.sos.SosActivity::class.java))
        }

        // bottom nav
        findViewById<View?>(R.id.navHome)?.setOnClickListener { /* here */ }
        findViewById<View?>(R.id.navHospital)?.setOnClickListener { startActivity(Intent(this, HospitalsActivity::class.java)) }
        findViewById<View?>(R.id.navProfile)?.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        findViewById<View?>(R.id.navSettings)?.setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
    }
}