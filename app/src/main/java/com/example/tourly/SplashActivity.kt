package com.example.tourly

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class SplashActivity : AppCompatActivity() {
    //private lateinit var guestBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        // Apply the splash theme (no action bar, mint background)
        setTheme(R.style.Theme_Tourly_Splash)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        val intent = Intent(this, HomeActivity::class.java)

        //guestBtn = findViewById(R.id.guest_login)

        // 👇 Add button click listener to go to HomeActivity
//        guestBtn.setOnClickListener {
//            val intent = Intent(this, HomeActivity::class.java)
//            startActivity(intent)
//            finish() // prevent coming back to splash
//        }

        // (Optional) keep splash auto-redirect if you still want it
//        lifecycleScope.launch {
//            delay(1200) // 1.2s splash screen delay
//            // startActivity(Intent(this@SplashActivity, MainActivity::class.java))
//            // finish()
//        }

        lifecycleScope.launch {
               startActivity(intent)
               finish() // prevent coming back to splash
        }
    }
}
