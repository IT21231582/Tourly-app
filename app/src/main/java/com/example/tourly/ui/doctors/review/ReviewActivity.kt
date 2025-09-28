package com.example.tourly.ui.doctors.review

import android.app.Dialog
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.Window
import android.view.WindowManager
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R

class ReviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        findViewById<ImageButton?>(R.id.btnBack)?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Fill header from intent (defaults for hospital flow)
        val name = intent.getStringExtra("name") ?: "Asiri hospital"
        val loc  = intent.getStringExtra("spec") ?: "Galle"
        val logo = intent.getIntExtra("logo", R.drawable.asiri)
        findViewById<TextView>(R.id.tvName).text = name
        findViewById<TextView>(R.id.tvLoc).text  = loc
        findViewById<ImageView>(R.id.imgLogo).setImageResource(logo)

        val et = findViewById<EditText>(R.id.etComment)
        val rb = findViewById<RatingBar>(R.id.rbScore)

        findViewById<Button>(R.id.btnAddReview).setOnClickListener {
            val text = et.text.toString().trim()
            val score = rb.rating.toInt()
            if (score <= 0) {
                Toast.makeText(this, "Please give a rating", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (text.isEmpty()) {
                et.error = "Please enter your comment"
                et.requestFocus()
                return@setOnClickListener
            }
            showDoneDialog()
        }
    }

    private fun showDoneDialog() {
        val dialog = Dialog(this, android.R.style.Theme_Translucent_NoTitleBar)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(LayoutInflater.from(this).inflate(R.layout.dialog_success, null, false))
        dialog.window?.apply {
            setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT)
            setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))
            setDimAmount(0f) // keep background visible like the mock
        }
        dialog.setCancelable(true)
        dialog.show()
        Handler(Looper.getMainLooper()).postDelayed({ dialog.dismiss() }, 1200)
    }
}