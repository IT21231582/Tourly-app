package com.example.tourly.ui.hospitals

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tourly.R
import com.example.tourly.data.HospitalRepository
import com.example.tourly.*
import com.example.tourly.ui.doctors.review.ReviewActivity

class HospitalsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hospitals)

        val rv = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvHospitals)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = HospitalsAdapter(HospitalRepository.all,
            onCard = { h ->
                startActivity(Intent(this, HospitalProfileActivity::class.java)
                    .putExtra("name", h.name)
                    .putExtra("loc", h.location)
                    .putExtra("logo", h.logoRes))
            },
            onCall = { _ -> startActivity(Intent(this, com.example.tourly.ui.doctors.detail.CallNowActivity::class.java)) },
            onReview = { h ->
                startActivity(Intent(this, ReviewActivity::class.java)
                    .putExtra("name", h.name)
                    .putExtra("spec", h.location)
                    .putExtra("logo", h.logoRes))
            }
        )

        findViewById<View?>(R.id.btnBack)?.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
        
        // bottom bar
        findViewById<View?>(R.id.navHome)?.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        findViewById<View?>(R.id.navHospital)?.setOnClickListener { /* here */ }
        findViewById<View?>(R.id.navProfile)?.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        findViewById<View?>(R.id.navSettings)?.setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
    }
}