package com.example.tourly.ui.doctors.detail

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R
import com.example.tourly.ui.doctors.review.ReviewActivity

class DoctorInfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_info)

        findViewById<ImageButton?>(R.id.btnBack)?.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
        findViewById<ImageView>(R.id.imgDoctor).setImageResource(intent.getIntExtra("photo", R.drawable.ic_person_24))
        findViewById<TextView>(R.id.tvName).text = intent.getStringExtra("name") ?: ""
        findViewById<TextView>(R.id.tvSpec).text = intent.getStringExtra("spec") ?: ""

        findViewById<android.widget.Button>(R.id.btnCallNow).setOnClickListener {
            startActivity(
                android.content.Intent(this, CallNowActivity::class.java)
                    .putExtra("mock", R.drawable.call_ui) // uses res/drawable/call_ui.png
            )
        }
        findViewById<Button>(R.id.btnAddReview).setOnClickListener {
            startActivity(Intent(this, ReviewActivity::class.java)
                .putExtra("name", intent.getStringExtra("name"))
                .putExtra("spec", intent.getStringExtra("spec"))
                .putExtra("logo", R.drawable.ic_person_24))
        }
    }
}