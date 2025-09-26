package com.example.tourly.ui.hospitals

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R
import com.example.tourly.ui.doctors.detail.CallNowActivity
import com.example.tourly.ui.doctors.review.ReviewActivity

class HospitalProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hospital_profile)

        findViewById<ImageButton?>(R.id.btnBack)?.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        findViewById<ImageView>(R.id.imgLogo).setImageResource(intent.getIntExtra("logo", R.drawable.ic_local_hospital_24))
        findViewById<TextView>(R.id.tvName).text = intent.getStringExtra("name") ?: ""
        findViewById<TextView>(R.id.tvLoc).text = intent.getStringExtra("loc") ?: ""

        findViewById<Button>(R.id.btnCall).setOnClickListener {
            startActivity(Intent(this, CallNowActivity::class.java))
        }
        findViewById<Button>(R.id.btnAddReview).setOnClickListener {
            startActivity(Intent(this, ReviewActivity::class.java)
                .putExtra("name", intent.getStringExtra("name"))
                .putExtra("spec", intent.getStringExtra("loc")))
        }
    }
}
