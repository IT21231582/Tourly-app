package com.example.tourly.ui.doctors.detail

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R
import com.example.tourly.ui.doctors.review.ReviewActivity

class DoctorInfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_info)

        findViewById<ImageButton>(R.id.btnBack)?.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        findViewById<LinearLayout>(R.id.btnAddReview).setOnClickListener {
            startActivity(Intent(this, ReviewActivity::class.java)
                .putExtra("name", "Dr. Janath Liyanage")
                .putExtra("spec", "Dermato-Genetics"))
        }

        findViewById<Button>(R.id.btnCallNow).setOnClickListener {
            startActivity(Intent(this, CallNowActivity::class.java))
        }
    }
}
