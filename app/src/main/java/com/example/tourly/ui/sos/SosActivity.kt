package com.example.tourly.ui.sos

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.*

class SosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sos)

        findViewById<View>(R.id.btnBack).setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        // Open dialer (no CALL permission needed)
        findViewById<View>(R.id.cardAmbulance).setOnClickListener { dial("1990") }
        findViewById<View>(R.id.cardPolice).setOnClickListener { dial("199") }
        findViewById<View>(R.id.cardTouristPolice).setOnClickListener { dial("1912") }

        // bottom nav
        findViewById<View>(R.id.navHome).setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        findViewById<View>(R.id.navHospital).setOnClickListener { startActivity(Intent(this, com.example.tourly.ui.hospitals.HospitalsActivity::class.java)) }
        findViewById<View>(R.id.navProfile).setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        findViewById<View>(R.id.navSettings).setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
    }

    private fun dial(number: String) {
        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))
    }
}
