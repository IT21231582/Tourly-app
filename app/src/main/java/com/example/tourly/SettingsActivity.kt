package com.example.tourly

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.ui.settings.NotificationSettingActivity
import com.example.tourly.ui.settings.PasswordManagerActivity
import com.example.tourly.ui.settings.DeleteAccountActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        findViewById<ImageButton?>(R.id.btnBack)?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        findViewById<View>(R.id.rowNotification).setOnClickListener {
            startActivity(Intent(this, NotificationSettingActivity::class.java))
        }
        findViewById<View>(R.id.rowPassword).setOnClickListener {
            startActivity(Intent(this, PasswordManagerActivity::class.java))
        }
        findViewById<View>(R.id.rowDelete).setOnClickListener {
            startActivity(Intent(this, DeleteAccountActivity::class.java))
        }
    }
}