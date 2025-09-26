package com.example.tourly.ui.doctors

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tourly.R
import com.example.tourly.data.DoctorRepository
import com.example.tourly.models.Doctor
import com.example.tourly.ui.doctors.detail.DoctorInfoActivity
import androidx.recyclerview.widget.RecyclerView

class DoctorsActivity : AppCompatActivity() {
    private lateinit var adapter: DoctorsAdapter
    private val all = DoctorRepository.all

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctors)

        val rv = findViewById<RecyclerView>(R.id.rvDoctors)
        adapter = DoctorsAdapter(all) { openDetail(it) }
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        val et = findViewById<EditText>(R.id.etSearch)
        val searchBtn = findViewById<ImageView>(R.id.ivDoSearch)
        searchBtn.setOnClickListener { filter(et.text.toString()) }
        
        // Back button
        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    private fun filter(q: String) {
        val trimmed = q.trim()
        if (trimmed.isEmpty()) { 
            adapter.submit(all)
            return 
        }
        val list = all.filter { d ->
            d.name.contains(trimmed, true) ||
            d.specialty.contains(trimmed, true)
        }
        adapter.submit(list)
    }

    private fun openDetail(d: Doctor) {
        val i = Intent(this, DoctorInfoActivity::class.java)
            .putExtra("name", d.name)
            .putExtra("spec", d.specialty)
            .putExtra("rating", d.rating)
            .putExtra("photo", d.photoRes)
        startActivity(i)
    }
}
