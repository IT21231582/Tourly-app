package com.example.tourly.ui.doctors.review

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R

class ReviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        findViewById<TextView>(R.id.tvDocName).text = intent.getStringExtra("name") ?: "Doctor"
        findViewById<TextView>(R.id.tvDocSpec).text = intent.getStringExtra("spec") ?: ""

        val et = findViewById<EditText>(R.id.etReview)
        findViewById<Button>(R.id.btnSubmitReview).setOnClickListener {
            val text = et.text.toString().trim()
            if (text.isEmpty()) { 
                et.error = "Please write a short review"
                return@setOnClickListener 
            }

            AlertDialog.Builder(this)
                .setIcon(R.drawable.ic_check_circle_24)
                .setTitle("Done")
                .setMessage("Your review was added.")
                .setPositiveButton("OK") { d, _ -> 
                    d.dismiss()
                    finish() 
                }
                .show()
        }
    }
}
