package com.example.tourly

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.ui.hospitals.HospitalsActivity
import com.example.tourly.ui.sos.SosActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Header/back
        findViewById<ImageButton?>(R.id.btnBack)?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Ensure avatar uses user.png
        findViewById<ImageView>(R.id.imgAvatar).setImageResource(R.drawable.user)

        // Row clicks (prototype behavior)
        fun stub(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        findViewById<View>(R.id.rowProfile).setOnClickListener {
            startActivity(Intent(this, com.example.tourly.ui.profile.EditProfileActivity::class.java))
        }
        findViewById<View>(R.id.rowFavorite).setOnClickListener { stub("Favorite tapped") }
        findViewById<View>(R.id.rowPayment).setOnClickListener { stub("Payment Method tapped") }
        findViewById<View>(R.id.rowPrivacy).setOnClickListener { stub("Privacy Policy tapped") }
        findViewById<View>(R.id.rowSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        findViewById<View>(R.id.rowHelp).setOnClickListener { stub("Help tapped") }
        findViewById<View>(R.id.rowLogout).setOnClickListener { showLogoutDialog() }

        // Bottom bar nav
        findViewById<View>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        findViewById<View>(R.id.navHospital).setOnClickListener {
            startActivity(Intent(this, HospitalsActivity::class.java))
        }
        findViewById<View>(R.id.navProfile).setOnClickListener { /* already here */ }
        findViewById<View>(R.id.navSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun showLogoutDialog() {
        val dialog = android.app.Dialog(this, android.R.style.Theme_Translucent_NoTitleBar)
        dialog.setContentView(layoutInflater.inflate(R.layout.dialog_logout, null, false))
        dialog.setCancelable(true)
        // Fill width/height
        dialog.window?.setLayout(
            android.view.WindowManager.LayoutParams.MATCH_PARENT,
            android.view.WindowManager.LayoutParams.MATCH_PARENT
        )
        dialog.show()

        dialog.findViewById<android.view.View>(R.id.btnCancel).setOnClickListener {
            dialog.dismiss() // back to profile
        }
        dialog.findViewById<android.view.View>(R.id.btnYes).setOnClickListener {
            dialog.dismiss()
            // Navigate to Login and clear back stack
            val intent = android.content.Intent(this, com.example.tourly.LoginActivity::class.java)
            intent.addFlags(
                android.content.Intent.FLAG_ACTIVITY_NEW_TASK or
                android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK
            )
            startActivity(intent)
            // optional: finish current just in case
            finish()
        }
    }
}