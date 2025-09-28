package com.example.tourly.ui.doctors

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tourly.R
import com.example.tourly.data.DoctorRepository
import com.example.tourly.ui.doctors.detail.DoctorInfoActivity
import com.example.tourly.*

class DoctorsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctors)

        val rv = findViewById<RecyclerView>(R.id.rvDoctors)
        rv.layoutManager = LinearLayoutManager(this)
        val adapter = DoctorsAdapter(DoctorRepository.all) { d ->
            startActivity(Intent(this, DoctorInfoActivity::class.java)
                .putExtra("name", d.name)
                .putExtra("spec", d.specialty)
                .putExtra("photo", d.photoRes))
        }
        rv.adapter = adapter

        findViewById<View?>(R.id.btnBack)?.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
        
        // bottom bar
        findViewById<View?>(R.id.navHome)?.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        findViewById<View?>(R.id.navHospital)?.setOnClickListener { startActivity(Intent(this, com.example.tourly.ui.hospitals.HospitalsActivity::class.java)) }
        findViewById<View?>(R.id.navProfile)?.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        findViewById<View?>(R.id.navSettings)?.setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
    }
}