package com.example.tourly.ui.hospitals

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tourly.R
import com.example.tourly.data.HospitalRepository
import com.example.tourly.models.Hospital
import com.example.tourly.ui.doctors.detail.CallNowActivity
import com.example.tourly.ui.doctors.review.ReviewActivity
import com.example.tourly.HomeActivity
import com.example.tourly.ProfileActivity
import com.example.tourly.SettingsActivity

class HospitalsActivity : AppCompatActivity() {
    private lateinit var adapter: HospitalsAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hospitals)

        adapter = HospitalsAdapter(HospitalRepository.all, ::openProfile, ::callHospital, ::reviewHospital)
        findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvHospitals).layoutManager = LinearLayoutManager(this)
        findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvHospitals).adapter = adapter

        // back button
        findViewById<View>(R.id.btnBack)?.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        // bottom bar wiring (safe if views exist)
        findViewById<View?>(R.id.navHome)?.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        findViewById<View?>(R.id.navHospital)?.setOnClickListener { /* already here */ }
        findViewById<View?>(R.id.navProfile)?.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        findViewById<View?>(R.id.navSettings)?.setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
    }

    private fun openProfile(h: Hospital) {
        startActivity(Intent(this, HospitalProfileActivity::class.java)
            .putExtra("name", h.name)
            .putExtra("loc", h.location)
            .putExtra("rating", h.rating)
            .putExtra("logo", h.logoRes))
    }
    private fun callHospital(h: Hospital) {
        startActivity(Intent(this, CallNowActivity::class.java))
    }
    private fun reviewHospital(h: Hospital) {
        startActivity(Intent(this, ReviewActivity::class.java)
            .putExtra("name", h.name)
            .putExtra("spec", h.location))
    }
}
